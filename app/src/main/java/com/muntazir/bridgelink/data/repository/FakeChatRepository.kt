package com.muntazir.bridgelink.data.repository

import com.muntazir.bridgelink.data.fake.FakeDataSource
import com.muntazir.bridgelink.data.model.Conversation
import com.muntazir.bridgelink.data.model.Message
import com.muntazir.bridgelink.data.model.MessageStatus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.random.Random

/**
 * In-memory stand-in for the Phase 2 broker connection. Sending a message
 * simulates the broker round trip: SENDING -> SENT -> DELIVERED, followed
 * by a canned reply from the peer.
 */
@Singleton
class FakeChatRepository @Inject constructor() : ChatRepository {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val messages = MutableStateFlow(FakeDataSource.messagesByConversation)
    private val unreadCounts = MutableStateFlow(mapOf("c1" to 1, "c2" to 1, "c3" to 2))

    override fun observeConversations(): Flow<List<Conversation>> =
        combine(messages, unreadCounts) { messageMap, unread ->
            FakeDataSource.contacts.mapNotNull { contact ->
                val last = messageMap[contact.id]?.maxByOrNull { it.timestamp }
                    ?: return@mapNotNull null
                Conversation(
                    id = contact.id,
                    contact = contact,
                    lastMessageText = last.text,
                    lastMessageTimestamp = last.timestamp,
                    isLastMessageFromMe = last.isFromMe,
                    lastMessageStatus = last.status.takeIf { last.isFromMe },
                    unreadCount = unread[contact.id] ?: 0,
                )
            }.sortedByDescending { it.lastMessageTimestamp }
        }

    override fun observeConversation(conversationId: String): Flow<Conversation?> =
        observeConversations().map { list -> list.find { it.id == conversationId } }

    override fun observeMessages(conversationId: String): Flow<List<Message>> =
        messages.map { it[conversationId].orEmpty().sortedBy { message -> message.timestamp } }

    override suspend fun sendMessage(conversationId: String, text: String) {
        val message = Message(
            id = UUID.randomUUID().toString(),
            conversationId = conversationId,
            text = text.trim(),
            timestamp = System.currentTimeMillis(),
            isFromMe = true,
            status = MessageStatus.SENDING,
        )
        appendMessage(conversationId, message)
        scope.launch { simulateBrokerRoundTrip(conversationId, message.id) }
    }

    override suspend fun markConversationRead(conversationId: String) {
        unreadCounts.update { it - conversationId }
    }

    private suspend fun simulateBrokerRoundTrip(conversationId: String, messageId: String) {
        delay(600)
        updateStatus(conversationId, messageId, MessageStatus.SENT)
        delay(900)
        updateStatus(conversationId, messageId, MessageStatus.DELIVERED)
        delay(Random.nextLong(1_500, 3_500))
        appendMessage(
            conversationId,
            Message(
                id = UUID.randomUUID().toString(),
                conversationId = conversationId,
                text = FakeDataSource.autoReplies.random(),
                timestamp = System.currentTimeMillis(),
                isFromMe = false,
            ),
        )
        updateStatus(conversationId, messageId, MessageStatus.READ)
    }

    private fun appendMessage(conversationId: String, message: Message) {
        messages.update { current ->
            current + (conversationId to current[conversationId].orEmpty() + message)
        }
    }

    private fun updateStatus(conversationId: String, messageId: String, status: MessageStatus) {
        messages.update { current ->
            val updated = current[conversationId].orEmpty().map { message ->
                if (message.id == messageId) message.copy(status = status) else message
            }
            current + (conversationId to updated)
        }
    }
}

package com.muntazir.bridgelink.data.repository

import com.muntazir.bridgelink.data.model.Conversation
import com.muntazir.bridgelink.data.model.Message
import kotlinx.coroutines.flow.Flow

interface ChatRepository {

    /** All conversations, newest activity first. */
    fun observeConversations(): Flow<List<Conversation>>

    /** Single conversation, or null once it no longer exists. */
    fun observeConversation(conversationId: String): Flow<Conversation?>

    /** Messages of one conversation in chronological order. */
    fun observeMessages(conversationId: String): Flow<List<Message>>

    suspend fun sendMessage(conversationId: String, text: String)

    suspend fun markConversationRead(conversationId: String)
}

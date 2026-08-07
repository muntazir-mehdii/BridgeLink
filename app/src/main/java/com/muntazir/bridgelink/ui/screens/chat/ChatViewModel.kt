package com.muntazir.bridgelink.ui.screens.chat

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.muntazir.bridgelink.data.model.Contact
import com.muntazir.bridgelink.data.model.Message
import com.muntazir.bridgelink.data.repository.ChatRepository
import com.muntazir.bridgelink.data.repository.ContactRepository
import com.muntazir.bridgelink.navigation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ChatUiState(
    val contact: Contact? = null,
    val messages: List<Message> = emptyList(),
    val isLoading: Boolean = false,
)

@HiltViewModel
class ChatViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val chatRepository: ChatRepository,
    contactRepository: ContactRepository,
) : ViewModel() {

    private val conversationId: String =
        checkNotNull(savedStateHandle[Screen.ARG_CONVERSATION_ID])

    private val draftFlow = MutableStateFlow("")

    /** Message draft typed into the input bar. */
    val draft: StateFlow<String> = draftFlow.asStateFlow()

    val uiState: StateFlow<ChatUiState> = combine(
        // In the fake data a conversation shares its id with the contact, so the
        // contact list also resolves chats that have no messages yet.
        contactRepository.observeContacts(),
        chatRepository.observeMessages(conversationId),
    ) { contacts, messages ->
        ChatUiState(
            contact = contacts.find { it.id == conversationId },
            messages = messages,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ChatUiState(isLoading = true),
    )

    init {
        viewModelScope.launch { chatRepository.markConversationRead(conversationId) }
    }

    fun onDraftChange(text: String) {
        draftFlow.value = text
    }

    fun sendMessage() {
        val text = draftFlow.value.trim()
        if (text.isEmpty()) return
        draftFlow.value = ""
        viewModelScope.launch { chatRepository.sendMessage(conversationId, text) }
    }
}

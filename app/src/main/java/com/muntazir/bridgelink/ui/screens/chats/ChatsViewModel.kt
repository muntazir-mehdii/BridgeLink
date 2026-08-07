package com.muntazir.bridgelink.ui.screens.chats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.muntazir.bridgelink.data.model.Conversation
import com.muntazir.bridgelink.data.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class ChatsUiState(
    val conversations: List<Conversation> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
)

@HiltViewModel
class ChatsViewModel @Inject constructor(
    chatRepository: ChatRepository,
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")

    val uiState: StateFlow<ChatsUiState> =
        combine(chatRepository.observeConversations(), searchQuery) { conversations, query ->
            ChatsUiState(
                conversations = conversations.filter {
                    query.isBlank() || it.contact.name.contains(query, ignoreCase = true)
                },
                searchQuery = query,
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ChatsUiState(isLoading = true),
        )

    fun onSearchQueryChange(query: String) {
        searchQuery.value = query
    }
}

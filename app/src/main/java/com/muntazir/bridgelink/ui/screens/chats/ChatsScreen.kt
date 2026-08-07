package com.muntazir.bridgelink.ui.screens.chats

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.muntazir.bridgelink.ui.components.ChatListItem
import com.muntazir.bridgelink.ui.components.EmptyState
import com.muntazir.bridgelink.ui.components.SearchField

/**
 * Chats tab inside Home: searchable conversation list.
 */
@Composable
fun ChatsScreen(
    onOpenChat: (conversationId: String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ChatsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(modifier = modifier.fillMaxSize()) {
        SearchField(
            query = uiState.searchQuery,
            onQueryChange = viewModel::onSearchQueryChange,
            placeholder = "Search chats",
        )
        when {
            uiState.isLoading -> {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.conversations.isEmpty() -> {
                EmptyState(
                    icon = Icons.AutoMirrored.Filled.Chat,
                    title = if (uiState.searchQuery.isBlank()) "No chats yet" else "No results",
                    subtitle = if (uiState.searchQuery.isBlank()) {
                        "Pick a contact to start messaging through the Pi"
                    } else {
                        "No chat matches \"${uiState.searchQuery}\""
                    },
                )
            }

            else -> {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(uiState.conversations, key = { it.id }) { conversation ->
                        ChatListItem(
                            conversation = conversation,
                            onClick = { onOpenChat(conversation.id) },
                        )
                    }
                }
            }
        }
    }
}

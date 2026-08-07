package com.muntazir.bridgelink.ui.screens.chat

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.muntazir.bridgelink.core.TimeFormat
import com.muntazir.bridgelink.ui.components.Avatar
import com.muntazir.bridgelink.ui.components.EmptyState
import com.muntazir.bridgelink.ui.components.MessageBubble
import com.muntazir.bridgelink.ui.components.MessageInputBar
import com.muntazir.bridgelink.ui.theme.OnlineGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    onNavigateBack: () -> Unit,
    viewModel: ChatViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val draft by viewModel.draft.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()

    // With reverseLayout the newest message sits at index 0; snap to it on arrival.
    LaunchedEffect(uiState.messages.size) {
        if (uiState.messages.isNotEmpty()) listState.animateScrollToItem(0)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    val contact = uiState.contact
                    if (contact != null) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Avatar(id = contact.id, name = contact.name, size = 38.dp)
                            Spacer(Modifier.width(10.dp))
                            Column {
                                Text(contact.name, style = MaterialTheme.typography.titleMedium)
                                Text(
                                    text = if (contact.isOnline) {
                                        "online"
                                    } else {
                                        TimeFormat.lastSeen(contact.lastSeenTimestamp)
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (contact.isOnline) {
                                        OnlineGreen
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                )
                            }
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* menu comes with Phase 2 */ }) {
                        Icon(Icons.Filled.MoreVert, contentDescription = "More options")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer,
                ),
            )
        },
        bottomBar = {
            MessageInputBar(
                text = draft,
                onTextChange = viewModel::onDraftChange,
                onSend = viewModel::sendMessage,
                modifier = Modifier.imePadding(),
            )
        },
    ) { innerPadding ->
        if (uiState.messages.isEmpty() && !uiState.isLoading) {
            EmptyState(
                icon = Icons.AutoMirrored.Filled.Chat,
                title = "No messages yet",
                subtitle = "Say salam — the Pi will relay it instantly 👋",
                modifier = Modifier.padding(innerPadding),
            )
        } else {
            LazyColumn(
                state = listState,
                reverseLayout = true,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                items(uiState.messages.asReversed(), key = { it.id }) { message ->
                    MessageBubble(message = message)
                }
            }
        }
    }
}

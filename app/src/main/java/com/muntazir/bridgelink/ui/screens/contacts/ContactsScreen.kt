package com.muntazir.bridgelink.ui.screens.contacts

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.muntazir.bridgelink.ui.components.ContactListItem
import com.muntazir.bridgelink.ui.components.EmptyState
import com.muntazir.bridgelink.ui.components.SearchField

/**
 * Contacts tab inside Home: alphabetically grouped devices on the broker.
 * Tapping a contact opens (or starts) the one-to-one chat.
 */
@Composable
fun ContactsScreen(
    onStartChat: (contactId: String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ContactsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(modifier = modifier.fillMaxSize()) {
        SearchField(
            query = uiState.searchQuery,
            onQueryChange = viewModel::onSearchQueryChange,
            placeholder = "Search contacts",
        )
        if (uiState.groupedContacts.isEmpty() && !uiState.isLoading) {
            EmptyState(
                icon = Icons.Filled.People,
                title = "No contacts found",
                subtitle = "Devices appear here once they register on the Pi broker",
            )
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                uiState.groupedContacts.forEach { (letter, contacts) ->
                    item(key = "header_$letter") {
                        Text(
                            text = letter.toString(),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 6.dp),
                        )
                    }
                    items(contacts, key = { it.id }) { contact ->
                        ContactListItem(
                            contact = contact,
                            onClick = { onStartChat(contact.id) },
                        )
                    }
                }
            }
        }
    }
}

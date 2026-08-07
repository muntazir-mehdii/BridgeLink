package com.muntazir.bridgelink.ui.screens.contacts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.muntazir.bridgelink.data.model.Contact
import com.muntazir.bridgelink.data.repository.ContactRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class ContactsUiState(
    /** Contacts grouped by first letter, keys sorted alphabetically. */
    val groupedContacts: Map<Char, List<Contact>> = emptyMap(),
    val searchQuery: String = "",
    val onlineCount: Int = 0,
    val isLoading: Boolean = false,
)

@HiltViewModel
class ContactsViewModel @Inject constructor(
    contactRepository: ContactRepository,
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")

    val uiState: StateFlow<ContactsUiState> =
        combine(contactRepository.observeContacts(), searchQuery) { contacts, query ->
            val filtered = contacts.filter {
                query.isBlank() || it.name.contains(query, ignoreCase = true)
            }
            ContactsUiState(
                groupedContacts = filtered
                    .groupBy { it.name.first().uppercaseChar() }
                    .toSortedMap(),
                searchQuery = query,
                onlineCount = contacts.count { it.isOnline },
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ContactsUiState(isLoading = true),
        )

    fun onSearchQueryChange(query: String) {
        searchQuery.value = query
    }
}

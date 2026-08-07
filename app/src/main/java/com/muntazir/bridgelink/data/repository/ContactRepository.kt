package com.muntazir.bridgelink.data.repository

import com.muntazir.bridgelink.data.model.Contact
import kotlinx.coroutines.flow.Flow

interface ContactRepository {

    /** Every device registered on the broker, sorted by name. */
    fun observeContacts(): Flow<List<Contact>>
}

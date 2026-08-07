package com.muntazir.bridgelink.data.repository

import com.muntazir.bridgelink.data.fake.FakeDataSource
import com.muntazir.bridgelink.data.model.Contact
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FakeContactRepository @Inject constructor() : ContactRepository {

    private val contacts = MutableStateFlow(FakeDataSource.contacts.sortedBy { it.name })

    override fun observeContacts(): Flow<List<Contact>> = contacts.asStateFlow()
}

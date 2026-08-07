package com.muntazir.bridgelink.di

import com.muntazir.bridgelink.data.repository.ChatRepository
import com.muntazir.bridgelink.data.repository.ContactRepository
import com.muntazir.bridgelink.data.repository.DeviceStatusRepository
import com.muntazir.bridgelink.data.repository.FakeChatRepository
import com.muntazir.bridgelink.data.repository.FakeContactRepository
import com.muntazir.bridgelink.data.repository.FakeDeviceStatusRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Swap these bindings for the real broker-backed implementations in Phase 2.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindChatRepository(impl: FakeChatRepository): ChatRepository

    @Binds
    @Singleton
    abstract fun bindContactRepository(impl: FakeContactRepository): ContactRepository

    @Binds
    @Singleton
    abstract fun bindDeviceStatusRepository(impl: FakeDeviceStatusRepository): DeviceStatusRepository
}

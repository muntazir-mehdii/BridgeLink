package com.muntazir.bridgelink.data.repository

import com.muntazir.bridgelink.data.model.BrokerStatus
import kotlinx.coroutines.flow.Flow

interface DeviceStatusRepository {

    /** Live broker health, refreshed periodically. */
    fun observeBrokerStatus(): Flow<BrokerStatus>

    /** Drops the current link and re-establishes it. */
    suspend fun reconnect()
}

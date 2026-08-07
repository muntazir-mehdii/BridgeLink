package com.muntazir.bridgelink.data.repository

import com.muntazir.bridgelink.data.fake.FakeDataSource
import com.muntazir.bridgelink.data.model.BrokerStatus
import com.muntazir.bridgelink.data.model.ConnectionState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.random.Random

/**
 * Emits a jittered copy of the sample broker snapshot so the Device Status
 * screen looks alive without any real networking.
 */
@Singleton
class FakeDeviceStatusRepository @Inject constructor() : DeviceStatusRepository {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val status = MutableStateFlow(FakeDataSource.brokerStatus)

    init {
        scope.launch {
            while (true) {
                delay(REFRESH_INTERVAL_MS)
                status.update { current ->
                    if (current.connectionState != ConnectionState.CONNECTED) return@update current
                    current.copy(
                        signalStrengthDbm = jitter(current.signalStrengthDbm, -70, -35),
                        latencyMs = jitter(current.latencyMs, 8, 60),
                        uptimeSeconds = current.uptimeSeconds + REFRESH_INTERVAL_MS / 1_000,
                        messagesRelayedToday = current.messagesRelayedToday + Random.nextInt(0, 3),
                    )
                }
            }
        }
    }

    override fun observeBrokerStatus(): Flow<BrokerStatus> = status.asStateFlow()

    override suspend fun reconnect() {
        status.update {
            it.copy(connectionState = ConnectionState.CONNECTING, latencyMs = 0, queuedMessages = 2)
        }
        delay(2_000)
        status.update {
            it.copy(connectionState = ConnectionState.CONNECTED, latencyMs = 14, queuedMessages = 0)
        }
    }

    private fun jitter(value: Int, min: Int, max: Int): Int =
        (value + Random.nextInt(-4, 5)).coerceIn(min, max)

    private companion object {
        const val REFRESH_INTERVAL_MS = 2_000L
    }
}

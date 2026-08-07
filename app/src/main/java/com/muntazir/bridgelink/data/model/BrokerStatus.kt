package com.muntazir.bridgelink.data.model

enum class ConnectionState {
    CONNECTED,
    CONNECTING,
    DISCONNECTED,
}

/**
 * Live health snapshot of the Raspberry Pi that relays every message.
 */
data class BrokerStatus(
    val connectionState: ConnectionState,
    val brokerName: String,
    val ipAddress: String,
    val networkSsid: String,
    val signalStrengthDbm: Int,
    val latencyMs: Int,
    val uptimeSeconds: Long,
    val connectedDevices: Int,
    val messagesRelayedToday: Int,
    val queuedMessages: Int,
)

package com.muntazir.bridgelink.data.fake

import com.muntazir.bridgelink.data.model.BrokerStatus
import com.muntazir.bridgelink.data.model.ConnectionState
import com.muntazir.bridgelink.data.model.Contact
import com.muntazir.bridgelink.data.model.Message
import com.muntazir.bridgelink.data.model.MessageStatus
import java.util.concurrent.TimeUnit

/**
 * Static sample data backing the fake repositories until the
 * real broker networking lands in Phase 2.
 */
object FakeDataSource {

    private val now = System.currentTimeMillis()

    private fun minutesAgo(minutes: Long): Long = now - TimeUnit.MINUTES.toMillis(minutes)

    private fun hoursAgo(hours: Long): Long = now - TimeUnit.HOURS.toMillis(hours)

    val contacts = listOf(
        Contact("c1", "Ali Raza", "Pixel 7", isOnline = true, lastSeenTimestamp = now),
        Contact("c2", "Sara Khan", "Galaxy S23", isOnline = true, lastSeenTimestamp = now),
        Contact("c3", "Hamza Ahmed", "Redmi Note 12", isOnline = false, lastSeenTimestamp = minutesAgo(12)),
        Contact("c4", "Fatima Noor", "OnePlus 11", isOnline = false, lastSeenTimestamp = minutesAgo(47)),
        Contact("c5", "Bilal Hussain", "Pixel 6a", isOnline = true, lastSeenTimestamp = now),
        Contact("c6", "Zainab Malik", "Galaxy A54", isOnline = false, lastSeenTimestamp = hoursAgo(3)),
        Contact("c7", "Usman Tariq", "Moto G84", isOnline = false, lastSeenTimestamp = hoursAgo(9)),
        Contact("c8", "Ayesha Iqbal", "Pixel 8 Pro", isOnline = true, lastSeenTimestamp = now),
    )

    val messagesByConversation: Map<String, List<Message>> = mapOf(
        "c1" to listOf(
            Message("m1", "c1", "Salam! Is the Pi broker online?", minutesAgo(58), isFromMe = false),
            Message("m2", "c1", "Yes, just rebooted it. Latency looks great.", minutesAgo(56), isFromMe = true, status = MessageStatus.READ),
            Message("m3", "c1", "Nice. Messages are coming through instantly now.", minutesAgo(54), isFromMe = false),
            Message("m4", "c1", "The mesh idea is really working out 🎉", minutesAgo(53), isFromMe = true, status = MessageStatus.READ),
            Message("m5", "c1", "Can you send me the setup script later?", minutesAgo(4), isFromMe = false),
        ),
        "c2" to listOf(
            Message("m6", "c2", "Are we still testing tonight?", hoursAgo(2), isFromMe = false),
            Message("m7", "c2", "Yes, 9 PM. Bring your phone on the same WiFi.", minutesAgo(90), isFromMe = true, status = MessageStatus.READ),
            Message("m8", "c2", "Done, connected to the Pi hotspot ✅", minutesAgo(25), isFromMe = false),
        ),
        "c3" to listOf(
            Message("m9", "c3", "Broker dropped my connection twice today.", hoursAgo(5), isFromMe = false),
            Message("m10", "c3", "I saw that in the logs, checking the WiFi channel.", hoursAgo(5), isFromMe = true, status = MessageStatus.DELIVERED),
        ),
        "c4" to listOf(
            Message("m11", "c4", "Loving the new dark theme!", hoursAgo(26), isFromMe = false),
            Message("m12", "c4", "Thanks! Telegram-inspired 😄", hoursAgo(25), isFromMe = true, status = MessageStatus.READ),
        ),
        "c5" to listOf(
            Message("m13", "c5", "Ping test: 12 ms through the broker.", hoursAgo(49), isFromMe = false),
            Message("m14", "c5", "That's faster than I expected!", hoursAgo(48), isFromMe = true, status = MessageStatus.READ),
        ),
        "c6" to listOf(
            Message("m15", "c6", "Add me to the group chat when it's ready.", hoursAgo(74), isFromMe = false),
        ),
    )

    val brokerStatus = BrokerStatus(
        connectionState = ConnectionState.CONNECTED,
        brokerName = "BridgeLink Pi",
        ipAddress = "192.168.4.1",
        networkSsid = "BridgeLink-Mesh",
        signalStrengthDbm = -48,
        latencyMs = 14,
        uptimeSeconds = TimeUnit.HOURS.toSeconds(37) + TimeUnit.MINUTES.toSeconds(12),
        connectedDevices = 5,
        messagesRelayedToday = 1284,
        queuedMessages = 0,
    )

    /** Canned replies used to simulate the peer answering through the broker. */
    val autoReplies = listOf(
        "Got it 👍",
        "Received through the Pi loud and clear!",
        "Okay, talk later.",
        "Nice, the relay is fast today.",
        "👀 interesting…",
    )
}

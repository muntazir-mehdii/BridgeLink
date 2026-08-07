package com.muntazir.bridgelink.data.model

/**
 * A peer device registered on the Raspberry Pi broker.
 * Phones never talk to each other directly, so a contact is identified
 * by the id the broker assigned to that device.
 */
data class Contact(
    val id: String,
    val name: String,
    val deviceName: String,
    val isOnline: Boolean,
    val lastSeenTimestamp: Long,
)

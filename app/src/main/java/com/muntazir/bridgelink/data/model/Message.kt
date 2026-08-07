package com.muntazir.bridgelink.data.model

enum class MessageStatus {
    /** Handed to the app, not yet accepted by the broker. */
    SENDING,

    /** Accepted by the Raspberry Pi broker. */
    SENT,

    /** Relayed by the broker to the recipient's phone. */
    DELIVERED,

    /** Opened by the recipient. */
    READ,
}

data class Message(
    val id: String,
    val conversationId: String,
    val text: String,
    val timestamp: Long,
    val isFromMe: Boolean,
    val status: MessageStatus = MessageStatus.SENT,
)

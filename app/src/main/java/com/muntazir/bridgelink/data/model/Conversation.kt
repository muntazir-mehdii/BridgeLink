package com.muntazir.bridgelink.data.model

data class Conversation(
    val id: String,
    val contact: Contact,
    val lastMessageText: String,
    val lastMessageTimestamp: Long,
    val isLastMessageFromMe: Boolean,
    val lastMessageStatus: MessageStatus?,
    val unreadCount: Int,
    val isPinned: Boolean = false,
)

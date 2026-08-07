package com.muntazir.bridgelink.navigation

/**
 * Top-level navigation destinations. Home hosts the Chats / Contacts /
 * Settings tabs itself, so those are not separate routes.
 */
sealed class Screen(val route: String) {

    data object Splash : Screen("splash")

    data object Home : Screen("home")

    data object Chat : Screen("chat/{$ARG_CONVERSATION_ID}") {
        fun routeFor(conversationId: String) = "chat/$conversationId"
    }

    data object DeviceStatus : Screen("device_status")

    companion object {
        const val ARG_CONVERSATION_ID = "conversationId"
    }
}

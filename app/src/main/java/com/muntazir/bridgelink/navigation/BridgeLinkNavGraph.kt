package com.muntazir.bridgelink.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.muntazir.bridgelink.ui.screens.chat.ChatScreen
import com.muntazir.bridgelink.ui.screens.devicestatus.DeviceStatusScreen
import com.muntazir.bridgelink.ui.screens.home.HomeScreen
import com.muntazir.bridgelink.ui.screens.splash.SplashScreen

@Composable
fun BridgeLinkNavGraph(
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashFinished = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onOpenChat = { conversationId ->
                    navController.navigate(Screen.Chat.routeFor(conversationId))
                },
                onOpenDeviceStatus = {
                    navController.navigate(Screen.DeviceStatus.route)
                },
            )
        }

        composable(Screen.Chat.route) {
            ChatScreen(
                onNavigateBack = { navController.popBackStack() },
            )
        }

        composable(Screen.DeviceStatus.route) {
            DeviceStatusScreen(
                onNavigateBack = { navController.popBackStack() },
            )
        }
    }
}

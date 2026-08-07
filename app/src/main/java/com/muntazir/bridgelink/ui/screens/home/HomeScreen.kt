package com.muntazir.bridgelink.ui.screens.home

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.muntazir.bridgelink.ui.components.ConnectionChip
import com.muntazir.bridgelink.ui.screens.chats.ChatsScreen
import com.muntazir.bridgelink.ui.screens.contacts.ContactsScreen
import com.muntazir.bridgelink.ui.screens.settings.SettingsScreen

/**
 * Home shell: top bar with the broker connection chip, bottom navigation
 * for the Chats / Contacts / Settings tabs, and a new-chat FAB on Chats.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onOpenChat: (conversationId: String) -> Unit,
    onOpenDeviceStatus: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val connectionState by viewModel.connectionState.collectAsStateWithLifecycle()
    var selectedTab by rememberSaveable { mutableStateOf(HomeTab.CHATS) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (selectedTab == HomeTab.CHATS) "BridgeLink" else selectedTab.label,
                        fontWeight = FontWeight.Bold,
                    )
                },
                actions = {
                    ConnectionChip(
                        connectionState = connectionState,
                        onClick = onOpenDeviceStatus,
                        modifier = Modifier.padding(end = 12.dp),
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer,
                ),
            )
        },
        bottomBar = {
            NavigationBar {
                HomeTab.entries.forEach { tab ->
                    val selected = tab == selectedTab
                    NavigationBarItem(
                        selected = selected,
                        onClick = { selectedTab = tab },
                        icon = {
                            Icon(
                                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                contentDescription = tab.label,
                            )
                        },
                        label = { Text(tab.label) },
                    )
                }
            }
        },
        floatingActionButton = {
            if (selectedTab == HomeTab.CHATS) {
                FloatingActionButton(
                    onClick = { selectedTab = HomeTab.CONTACTS },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                ) {
                    Icon(Icons.Filled.Edit, contentDescription = "New chat")
                }
            }
        },
    ) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding)
        when (selectedTab) {
            HomeTab.CHATS -> ChatsScreen(onOpenChat = onOpenChat, modifier = contentModifier)
            HomeTab.CONTACTS -> ContactsScreen(onStartChat = onOpenChat, modifier = contentModifier)
            HomeTab.SETTINGS -> SettingsScreen(
                onOpenDeviceStatus = onOpenDeviceStatus,
                modifier = contentModifier,
            )
        }
    }
}

package com.muntazir.bridgelink.ui.screens.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MarkChatRead
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Router
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.muntazir.bridgelink.ui.components.Avatar

/**
 * Settings tab inside Home: profile card, messaging preferences and
 * the entry point to the broker's Device Status screen.
 */
@Composable
fun SettingsScreen(
    onOpenDeviceStatus: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
    ) {
        ProfileCard(
            displayName = uiState.displayName,
            deviceName = uiState.deviceName,
            brokerDeviceId = uiState.brokerDeviceId,
        )

        SectionLabel("Messaging")
        ToggleRow(
            icon = Icons.Filled.Notifications,
            title = "Notifications",
            subtitle = "Alert when the broker relays a new message",
            checked = uiState.notificationsEnabled,
            onCheckedChange = viewModel::onNotificationsToggled,
        )
        ToggleRow(
            icon = Icons.AutoMirrored.Filled.VolumeUp,
            title = "Message sounds",
            subtitle = "Play a tone for incoming messages",
            checked = uiState.messageSounds,
            onCheckedChange = viewModel::onMessageSoundsToggled,
        )
        ToggleRow(
            icon = Icons.Filled.MarkChatRead,
            title = "Read receipts",
            subtitle = "Let others see when you read their messages",
            checked = uiState.readReceipts,
            onCheckedChange = viewModel::onReadReceiptsToggled,
        )

        SectionLabel("Connection")
        NavigationRow(
            icon = Icons.Filled.Router,
            title = "Device status",
            subtitle = "Raspberry Pi broker health and statistics",
            onClick = onOpenDeviceStatus,
        )

        SectionLabel("About")
        NavigationRow(
            icon = Icons.Filled.Info,
            title = "BridgeLink",
            subtitle = uiState.appVersion,
            onClick = { },
        )
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun ProfileCard(displayName: String, deviceName: String, brokerDeviceId: String) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainer,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = MaterialTheme.shapes.large,
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Avatar(id = brokerDeviceId, name = displayName, size = 60.dp)
            Spacer(Modifier.width(16.dp))
            Column {
                Text(displayName, style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "$deviceName · id $brokerDeviceId",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 4.dp),
    )
}

@Composable
private fun SettingsRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    trailing: @Composable () -> Unit = {},
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        trailing()
    }
}

@Composable
private fun ToggleRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    SettingsRow(icon = icon, title = title, subtitle = subtitle) {
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun NavigationRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
) {
    Column {
        SettingsRow(
            icon = icon,
            title = title,
            subtitle = subtitle,
            modifier = Modifier.clickable(onClick = onClick),
        )
        HorizontalDivider(
            modifier = Modifier.padding(start = 56.dp),
            color = MaterialTheme.colorScheme.outlineVariant,
        )
    }
}

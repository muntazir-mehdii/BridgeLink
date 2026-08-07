package com.muntazir.bridgelink.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.muntazir.bridgelink.data.model.ConnectionState
import com.muntazir.bridgelink.data.model.MessageStatus
import com.muntazir.bridgelink.ui.theme.OnlineGreen

/**
 * Tick marks for outgoing messages: clock while sending, single tick
 * when the broker accepted it, double tick on delivery, tinted on read.
 */
@Composable
fun MessageStatusIcon(
    status: MessageStatus,
    modifier: Modifier = Modifier,
    tint: Color = MaterialTheme.colorScheme.onSurfaceVariant,
) {
    val (icon, iconTint) = when (status) {
        MessageStatus.SENDING -> Icons.Filled.Schedule to tint
        MessageStatus.SENT -> Icons.Filled.Done to tint
        MessageStatus.DELIVERED -> Icons.Filled.DoneAll to tint
        MessageStatus.READ -> Icons.Filled.DoneAll to MaterialTheme.colorScheme.primary
    }
    Icon(
        imageVector = icon,
        contentDescription = status.name.lowercase(),
        tint = iconTint,
        modifier = modifier.size(15.dp),
    )
}

/**
 * Compact broker connection chip shown in the Home top bar.
 * Tapping it opens the Device Status screen.
 */
@Composable
fun ConnectionChip(
    connectionState: ConnectionState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val (label, color, icon) = when (connectionState) {
        ConnectionState.CONNECTED -> Triple("Pi", OnlineGreen, Icons.Filled.Wifi)
        ConnectionState.CONNECTING -> Triple("…", MaterialTheme.colorScheme.tertiary, Icons.Filled.Wifi)
        ConnectionState.DISCONNECTED ->
            Triple("Off", MaterialTheme.colorScheme.error, Icons.Filled.WifiOff)
    }
    AssistChip(
        onClick = onClick,
        modifier = modifier,
        label = { Text(label, style = MaterialTheme.typography.labelMedium) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = "Broker status",
                tint = color,
                modifier = Modifier.size(16.dp),
            )
        },
    )
}

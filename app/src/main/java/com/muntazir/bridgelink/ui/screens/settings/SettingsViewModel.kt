package com.muntazir.bridgelink.ui.screens.settings

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class SettingsUiState(
    val displayName: String = "Muntazir Mehdi",
    val deviceName: String = "This device",
    val brokerDeviceId: String = "BL-7F2A-91C4",
    val notificationsEnabled: Boolean = true,
    val messageSounds: Boolean = true,
    val readReceipts: Boolean = true,
    val appVersion: String = "1.0 · Phase 1 (UI only)",
)

/**
 * Settings are UI-only for now; values live in memory and reset with the
 * process. A preferences repository replaces this in Phase 2.
 */
@HiltViewModel
class SettingsViewModel @Inject constructor() : ViewModel() {

    private val state = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = state.asStateFlow()

    fun onNotificationsToggled(enabled: Boolean) {
        state.update { it.copy(notificationsEnabled = enabled) }
    }

    fun onMessageSoundsToggled(enabled: Boolean) {
        state.update { it.copy(messageSounds = enabled) }
    }

    fun onReadReceiptsToggled(enabled: Boolean) {
        state.update { it.copy(readReceipts = enabled) }
    }
}

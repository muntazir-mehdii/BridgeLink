package com.muntazir.bridgelink.ui.screens.devicestatus

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.muntazir.bridgelink.data.model.BrokerStatus
import com.muntazir.bridgelink.data.repository.DeviceStatusRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DeviceStatusUiState(
    val status: BrokerStatus? = null,
    val isLoading: Boolean = false,
)

@HiltViewModel
class DeviceStatusViewModel @Inject constructor(
    private val deviceStatusRepository: DeviceStatusRepository,
) : ViewModel() {

    val uiState: StateFlow<DeviceStatusUiState> =
        deviceStatusRepository.observeBrokerStatus()
            .map { DeviceStatusUiState(status = it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = DeviceStatusUiState(isLoading = true),
            )

    fun onReconnectClick() {
        viewModelScope.launch { deviceStatusRepository.reconnect() }
    }
}

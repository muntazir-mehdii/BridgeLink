package com.muntazir.bridgelink.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.muntazir.bridgelink.data.model.ConnectionState
import com.muntazir.bridgelink.data.repository.DeviceStatusRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Exposes the broker connection state for the chip in the Home top bar.
 * Tab contents have their own ViewModels.
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    deviceStatusRepository: DeviceStatusRepository,
) : ViewModel() {

    val connectionState: StateFlow<ConnectionState> =
        deviceStatusRepository.observeBrokerStatus()
            .map { it.connectionState }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = ConnectionState.CONNECTED,
            )
}

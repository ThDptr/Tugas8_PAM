package com.example.pam7sql.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam7sql.data.local.SettingsManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

import com.example.pam7sql.domain.model.BatteryInfo
import com.example.pam7sql.domain.model.DeviceInfo
import com.example.pam7sql.domain.model.DeviceInfoData
import com.example.pam7sql.domain.model.BatteryInfoData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SettingsViewModel(
    private val settingsManager: SettingsManager,
    private val deviceInfo: DeviceInfo,
    private val batteryInfo: BatteryInfo
) : ViewModel() {

    private val _deviceInfoState = MutableStateFlow(deviceInfo.getInfo())
    val deviceInfoState = _deviceInfoState.asStateFlow()

    private val _batteryInfoState = MutableStateFlow(batteryInfo.getBatteryInfo())
    val batteryInfoState = _batteryInfoState.asStateFlow()

    val currentTheme: StateFlow<String> = settingsManager.themeFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SettingsManager.THEME_SYSTEM)

    val currentSortOrder: StateFlow<String> = settingsManager.sortOrderFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SettingsManager.SORT_UPDATED)

    fun changeTheme(theme: String) {
        viewModelScope.launch { settingsManager.setTheme(theme) }
    }

    fun changeSortOrder(order: String) {
        viewModelScope.launch { settingsManager.setSortOrder(order) }
    }
}

package com.example.pam7sql.domain.model

import kotlinx.coroutines.flow.Flow

data class DeviceInfoData(
    val deviceName: String,
    val osVersion: String,
    val appVersion: String
)

interface DeviceInfo {
    fun getInfo(): DeviceInfoData
}

data class BatteryInfoData(
    val level: Int,
    val isCharging: Boolean
)

interface BatteryInfo {
    fun getBatteryInfo(): BatteryInfoData
}

interface NetworkMonitor {
    fun isConnected(): Boolean
    fun observeConnectivity(): Flow<Boolean>
}

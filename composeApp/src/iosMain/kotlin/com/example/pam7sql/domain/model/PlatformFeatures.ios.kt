package com.example.pam7sql.domain.model

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import platform.UIKit.UIDevice
import platform.Foundation.NSBundle
import platform.UIKit.UIDeviceBatteryState
import kotlinx.coroutines.flow.asStateFlow

class IosDeviceInfo : DeviceInfo {
    override fun getInfo(): DeviceInfoData {
        val device = UIDevice.currentDevice
        return DeviceInfoData(
            deviceName = "${device.model} (${device.name})",
            osVersion = "${device.systemName} ${device.systemVersion}",
            appVersion = NSBundle.mainBundle.infoDictionary?.get("CFBundleShortVersionString") as? String ?: "1.0"
        )
    }
}

class IosBatteryInfo : BatteryInfo {
    init {
        UIDevice.currentDevice.batteryMonitoringEnabled = true
    }
    override fun getBatteryInfo(): BatteryInfoData {
        val device = UIDevice.currentDevice
        val level = (device.batteryLevel * 100).toInt()
        val isCharging = device.batteryState == UIDeviceBatteryState.UIDeviceBatteryStateCharging ||
                        device.batteryState == UIDeviceBatteryState.UIDeviceBatteryStateFull
        return BatteryInfoData(if (level < 0) 0 else level, isCharging)
    }
}

// Simple implementation for iOS Network Monitoring
class IosNetworkMonitor : NetworkMonitor {
    private val _isConnected = MutableStateFlow(true)
    
    override fun isConnected(): Boolean = _isConnected.value

    override fun observeConnectivity(): Flow<Boolean> = _isConnected.asStateFlow()
}

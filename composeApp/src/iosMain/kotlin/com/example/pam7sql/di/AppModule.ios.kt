package com.example.pam7sql.di

import com.example.pam7sql.data.local.DatabaseDriverFactory
import com.example.pam7sql.domain.model.*
import com.russhwolf.settings.NSUserDefaultsSettings
import com.russhwolf.settings.ObservableSettings
import org.koin.core.module.Module
import org.koin.dsl.module
import platform.Foundation.NSUserDefaults

actual fun platformModule(): Module = module {
    single { DatabaseDriverFactory() }
    single<DeviceInfo> { IosDeviceInfo() }
    single<BatteryInfo> { IosBatteryInfo() }
    single<NetworkMonitor> { IosNetworkMonitor() }
    single<ObservableSettings> { NSUserDefaultsSettings(NSUserDefaults.standardUserDefaults) }
}

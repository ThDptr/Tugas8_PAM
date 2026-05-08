package com.example.pam7sql.di

import com.example.pam7sql.data.local.DatabaseDriverFactory
import com.example.pam7sql.domain.model.AndroidBatteryInfo
import com.example.pam7sql.domain.model.AndroidDeviceInfo
import com.example.pam7sql.domain.model.AndroidNetworkMonitor
import com.example.pam7sql.domain.model.BatteryInfo
import com.example.pam7sql.domain.model.DeviceInfo
import com.example.pam7sql.domain.model.NetworkMonitor
import com.russhwolf.settings.ObservableSettings
import com.russhwolf.settings.SharedPreferencesSettings
import org.koin.core.module.Module
import org.koin.dsl.module
import android.content.Context
import android.content.SharedPreferences

actual fun platformModule(): Module = module {
    single { DatabaseDriverFactory(get()) }
    single<DeviceInfo> { AndroidDeviceInfo(get()) }
    single<BatteryInfo> { AndroidBatteryInfo(get()) }
    single<NetworkMonitor> { AndroidNetworkMonitor(get()) }
    single<ObservableSettings> { 
        val prefs: SharedPreferences = get<Context>().getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        SharedPreferencesSettings(prefs)
    }
}

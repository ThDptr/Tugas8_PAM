package com.example.pam7sql.presentation.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.pam7sql.data.local.SettingsManager

import androidx.compose.ui.text.font.FontWeight

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onNavigateBack: () -> Unit
) {
    val currentTheme by viewModel.currentTheme.collectAsState()
    val currentSortOrder by viewModel.currentSortOrder.collectAsState()
    val deviceInfo by viewModel.deviceInfoState.collectAsState()
    val batteryInfo by viewModel.batteryInfoState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("THD Settings", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            SettingsSectionHeader("Device Information")
            InfoRow("Device Name", deviceInfo.deviceName)
            InfoRow("OS Version", deviceInfo.osVersion)
            InfoRow("App Version", deviceInfo.appVersion)
            
            HorizontalDivider()
            
            SettingsSectionHeader("Battery Status")
            InfoRow("Battery Level", "${batteryInfo.level}%")
            InfoRow("Charging", if (batteryInfo.isCharging) "Yes" else "No")

            HorizontalDivider()

            SettingsSectionHeader("Theme")
            Column(modifier = Modifier.selectableGroup()) {
                listOf(
                    SettingsManager.THEME_SYSTEM to "System Default",
                    SettingsManager.THEME_LIGHT to "Light",
                    SettingsManager.THEME_DARK to "Dark"
                ).forEach { (value, label) ->
                    RadioOptionRow(
                        label = label,
                        selected = currentTheme == value,
                        onClick = { viewModel.changeTheme(value) }
                    )
                }
            }

            HorizontalDivider()

            SettingsSectionHeader("Sort Notes By")
            Column(modifier = Modifier.selectableGroup()) {
                listOf(
                    SettingsManager.SORT_UPDATED to "Last Updated",
                    SettingsManager.SORT_CREATED to "Date Created",
                    SettingsManager.SORT_TITLE to "Title (A-Z)"
                ).forEach { (value, label) ->
                    RadioOptionRow(
                        label = label,
                        selected = currentSortOrder == value,
                        onClick = { viewModel.changeSortOrder(value) }
                    )
                }
            }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun SettingsSectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
private fun RadioOptionRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .selectable(selected = selected, onClick = onClick, role = Role.RadioButton)
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = selected, onClick = null)
        Spacer(Modifier.width(12.dp))
        Text(text = label, style = MaterialTheme.typography.bodyLarge)
    }
}

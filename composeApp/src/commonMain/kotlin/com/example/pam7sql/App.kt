package com.example.pam7sql

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pam7sql.data.local.SettingsManager
import com.example.pam7sql.domain.model.NetworkMonitor
import com.example.pam7sql.presentation.notes.NoteEditorViewModel
import com.example.pam7sql.presentation.notes.NoteEditorScreen
import com.example.pam7sql.presentation.notes.NotesListScreen
import com.example.pam7sql.presentation.notes.NotesViewModel
import com.example.pam7sql.presentation.settings.SettingsScreen
import com.example.pam7sql.presentation.settings.SettingsViewModel
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

// Simple in-memory navigation
sealed interface Screen {
    data object NotesList : Screen
    data class NoteEditor(val noteId: Long? = null) : Screen
    data object Settings : Screen
}

val Gold = Color(0xFFFFD700)
val DarkGold = Color(0xFFB8860B)
val LightGold = Color(0xFFFFE44D)

val DarkColorScheme = darkColorScheme(
    primary = Gold,
    onPrimary = Color.Black,
    primaryContainer = DarkGold,
    onPrimaryContainer = Color.White,
    secondary = Gold,
    onSecondary = Color.Black,
    background = Color.Black,
    onBackground = Color.White,
    surface = Color(0xFF121212),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF1E1E1E),
    onSurfaceVariant = Gold
)

val LightColorScheme = lightColorScheme(
    primary = DarkGold,
    onPrimary = Color.White,
    primaryContainer = Gold,
    onPrimaryContainer = Color.Black,
    secondary = DarkGold,
    onSecondary = Color.White,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color.White,
    onSurface = Color.Black,
    surfaceVariant = Color(0xFFF5F5F5),
    onSurfaceVariant = DarkGold
)

@Composable
fun App() {
    val settingsManager = koinInject<SettingsManager>()
    val networkMonitor = koinInject<NetworkMonitor>()
    
    val theme by settingsManager.themeFlow.collectAsState(initial = SettingsManager.THEME_SYSTEM)
    val isConnected by networkMonitor.observeConnectivity().collectAsState(initial = true)

    val colorScheme = when (theme) {
        SettingsManager.THEME_DARK -> DarkColorScheme
        SettingsManager.THEME_LIGHT -> LightColorScheme
        else -> if (isSystemInDarkTheme()) DarkColorScheme else LightColorScheme
    }

    MaterialTheme(colorScheme = colorScheme) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column {
                AnimatedVisibility(
                    visible = !isConnected,
                    enter = expandVertically(),
                    exit = shrinkVertically()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.Red)
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.WifiOff,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("No Internet Connection", color = Color.White, fontSize = 14.sp)
                        }
                    }
                }
                
                var currentScreen by remember { mutableStateOf<Screen>(Screen.NotesList) }

                Box(modifier = Modifier.weight(1f)) {
                    when (val screen = currentScreen) {
                        is Screen.NotesList -> {
                            val vm = koinViewModel<NotesViewModel>()
                            NotesListScreen(
                                viewModel = vm,
                                onAddNote = { currentScreen = Screen.NoteEditor(null) },
                                onEditNote = { id -> currentScreen = Screen.NoteEditor(id) },
                                onSettingsClick = { currentScreen = Screen.Settings }
                            )
                        }
                        is Screen.NoteEditor -> {
                            val vm = koinViewModel<NoteEditorViewModel>()
                            NoteEditorScreen(
                                viewModel = vm,
                                noteId = screen.noteId,
                                onNavigateBack = { currentScreen = Screen.NotesList }
                            )
                        }
                        is Screen.Settings -> {
                            val vm = koinViewModel<SettingsViewModel>()
                            SettingsScreen(
                                viewModel = vm,
                                onNavigateBack = { currentScreen = Screen.NotesList }
                            )
                        }
                    }
                }
            }
        }
    }
}

// expect/actual for system dark theme detection
@Composable
expect fun isSystemInDarkTheme(): Boolean

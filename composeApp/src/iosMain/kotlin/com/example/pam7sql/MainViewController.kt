package com.example.pam7sql

import androidx.compose.ui.window.ComposeUIViewController
import com.example.pam7sql.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App()
}

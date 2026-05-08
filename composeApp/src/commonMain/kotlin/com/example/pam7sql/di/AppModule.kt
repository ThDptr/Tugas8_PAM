package com.example.pam7sql.di

import com.example.pam7sql.data.local.NoteLocalDataSource
import com.example.pam7sql.data.local.SettingsManager
import com.example.pam7sql.data.repository.NoteRepository
import com.example.pam7sql.presentation.notes.NoteEditorViewModel
import com.example.pam7sql.presentation.notes.NotesViewModel
import com.example.pam7sql.presentation.settings.SettingsViewModel
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf

expect fun platformModule(): Module

val commonModule = module {
    singleOf(::SettingsManager)
    singleOf(::NoteLocalDataSource)
    singleOf(::NoteRepository)
    
    factoryOf(::NotesViewModel)
    factoryOf(::NoteEditorViewModel)
    factoryOf(::SettingsViewModel)
}

fun initKoin(appDeclaration: org.koin.dsl.KoinAppDeclaration = {}) =
    startKoin {
        appDeclaration()
        modules(commonModule, platformModule())
    }

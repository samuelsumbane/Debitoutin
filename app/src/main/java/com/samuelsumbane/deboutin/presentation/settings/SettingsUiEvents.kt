package com.samuelsumbane.deboutin.presentation.settings

import com.samuelsumbane.deboutin.core.AppMode

sealed interface SettingsUiEvents {
    data class OnUpdateTheme(val newTheme: String) : SettingsUiEvents
    data class OnUpdateIdiom(val newIdiom: String) : SettingsUiEvents
    data class OnUpdateCurrency(val newCurrency: String) : SettingsUiEvents
}
package com.samuelsumbane.deboutin.presentation.settings

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.runtime.MutableState
import androidx.core.os.LocaleListCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samuelsumbane.deboutin.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val settingRepo: SettingsRepository
) : ViewModel() {
    private val _settingState = MutableStateFlow(SettingUiState())
    val settingUiState = _settingState.asStateFlow()

    fun updateState(block: (SettingUiState) -> SettingUiState) = _settingState.update(block)

    init {
        viewModelScope.launch {
            loadSettings()
            loadThemeInFlow()
        }
    }

    fun onEvent(event: SettingsUiEvents) {
        when (event) {
            is SettingsUiEvents.OnUpdateTheme -> saveTheme(event.newTheme)
            is SettingsUiEvents.OnUpdateIdiom -> changeLanguage(event.newIdiom)
            is SettingsUiEvents.OnUpdateCurrency -> saveCurrency(event.newCurrency)
        }
    }

    suspend fun loadSettings() {
        val savedCurrency = settingRepo.getCurrency()
        val sortDebitsOptionIndex = settingRepo.getSortDebitsOptionIndex()

        updateState {
            it.copy(
                currency = savedCurrency,
                sortDebitsOptionIdex = sortDebitsOptionIndex
            )
        }
    }

    fun loadThemeInFlow() {
        viewModelScope.launch {
            settingRepo.getTheme().collect { newTheme ->
                updateState { it.copy(theme = newTheme) }
            }
        }
    }


    fun saveTheme(newTheme: String) {
        viewModelScope.launch {
            updateState { it.copy(theme = newTheme) }
            settingRepo.saveTheme(newTheme)
        }
    }


    fun changeLanguage(language: String) {
        AppCompatDelegate.setApplicationLocales(
            LocaleListCompat.forLanguageTags(language)
        )
        val localeList = LocaleListCompat.forLanguageTags(language)
        AppCompatDelegate.setApplicationLocales(localeList)
    }

    fun saveCurrency(newCurrency: String) {
        viewModelScope.launch {
            updateState { it.copy(currency = newCurrency) }
            settingRepo.saveCurrency(newCurrency)
        }
    }

    fun saveSortDebitsOptionIndex(index: Int) {
        viewModelScope.launch {
            updateState { it.copy(sortDebitsOptionIdex = index) }
            settingRepo.saveSortDebitsOptionIndex(index)
        }
    }
}
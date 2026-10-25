package com.samuelsumbane.deboutin.presentation.settings

import androidx.compose.runtime.MutableState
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
        }
    }

    fun onEvent(event: SettingsUiEvents) {
        when (event) {
            is SettingsUiEvents.OnUpdateTheme -> saveTheme(event.newTheme)
            is SettingsUiEvents.OnUpdateIdiom -> saveIdiom(event.newIdiom)
            is SettingsUiEvents.OnUpdateCurrency -> saveCurrency(event.newCurrency)
        }
    }
    suspend fun loadSettings() {
        val savedIdiom = settingRepo.getIdiom()
        val savedTheme = settingRepo.getTheme()
        val savedCurrency = settingRepo.getCurrency()

        updateState {
            it.copy(
                theme = savedTheme,
                idiom = savedIdiom,
                currency = savedCurrency
            )
        }
    }

    fun saveTheme(newTheme: String) {
        viewModelScope.launch {
            updateState { it.copy(theme = newTheme) }
            settingRepo.saveTheme(newTheme)
        }
    }

    fun saveIdiom(newIdiom: String) {
        viewModelScope.launch {
            updateState { it.copy(idiom = newIdiom) }
            settingRepo.saveIdiom(newIdiom)
        }
    }

    fun saveCurrency(newCurrency: String) {
        viewModelScope.launch {
            updateState { it.copy(currency = newCurrency) }
            settingRepo.saveCurrency(newCurrency)
        }
    }
}
package com.samuelsumbane.deboutin.presentation.settings

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import com.samuelsumbane.deboutin.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SettingsViewModel(
    private val settingRepo: SettingsRepository
) : ViewModel() {
    private val _settingState = MutableStateFlow(SettingUiState())
    val settingUiState = _settingState.asStateFlow()

    fun updateState(block: (SettingUiState) -> SettingUiState) = _settingState.update(block)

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
}
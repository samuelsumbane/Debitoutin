package com.samuelsumbane.deboutin.presentation.lockpage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samuelsumbane.deboutin.domain.SettingsManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.concurrent.locks.Lock

class LockAppViewModel(private val settingsManager: SettingsManager) : ViewModel() {
    private val _state = MutableStateFlow(LockAppUiState())
    val lockAppUiState = _state.asStateFlow()

    fun updateState(block: (LockAppUiState) -> LockAppUiState) = _state.update(block)
     fun addNewNumber(number: String) {
         if (lockAppUiState.value.typedPIN.toInt() < 4) updateState { it.copy(typedPIN = lockAppUiState.value.typedPIN + number) }
    }

    fun removeLastNumber() {
        if (lockAppUiState.value.typedPIN.isNotBlank()) updateState { it.copy(typedPIN = lockAppUiState.value.typedPIN.drop(1)) }
    }

    fun savePIN() {
        if (lockAppUiState.value.typedPIN.toInt() < 4) return
        viewModelScope.launch {
            settingsManager.saveValue(settingsManager.app_pin, lockAppUiState.value.typedPIN.toInt())
        }
    }
}
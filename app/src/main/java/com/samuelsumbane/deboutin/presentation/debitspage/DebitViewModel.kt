package com.samuelsumbane.deboutin.presentation.debitspage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.domain.repository.DebitRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DebitViewModel(private val repo: DebitRepository) : ViewModel() {
    private val _state = MutableStateFlow(DebitsUiState())
    val debitsUiState = _state.asStateFlow()

    fun updateState(block: (DebitsUiState) -> DebitsUiState) = _state.update(block)

    init { getDebits() }

     fun onEvent(event: DebitUiEvents) {
        when (event) {
            is DebitUiEvents.OnPayDebit -> pay(event.debitId, event.debitAmount)
            is DebitUiEvents.OnDeleteDebit -> deleteDebit(event.debitId)
        }
    }
    fun getDebits() {
        val allDebits = repo.getDebits()
        updateState {
            it.copy(
                allDebits = allDebits,
                inDebits = allDebits.filter { it.type == DebitType.In },
                outDebits = allDebits.filter { it.type == DebitType.Out }
            )
        }
    }

    private fun pay(debitId: Int, amount: Double) {
        viewModelScope.launch {
            debitsUiState.value.allDebits
                .find { it.debitId == debitId }
                ?.let { debit ->
                    repo.changePaidAmount(debitId, amount)
                }
        }
    }

    private fun deleteDebit(debitId: Int) {
        viewModelScope.launch {
            repo.deleteDebit(debitId)
        }
    }
}
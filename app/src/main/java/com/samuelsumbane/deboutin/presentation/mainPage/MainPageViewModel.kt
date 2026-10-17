package com.samuelsumbane.deboutin.presentation.mainPage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samuelsumbane.deboutin.domain.model.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.domain.repository.DebitRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainPageViewModel(private val repo: DebitRepository) : ViewModel() {

    private val _state = MutableStateFlow(MainPageUiState())
    val homePageUiState = _state.asStateFlow()

     init {
         viewModelScope.launch {
             repo.getDebits().collect { debits ->
                 val totalToPay = getTotalToPay(debits)
                 val totalToBePaid = getTotalToBePaid(debits)
                 _state.update { it.copy(totalToPay = totalToPay, totalToBePaid = totalToBePaid) }
             }
         }
     }

    /*fun resetUiState() {
        _state.value = MainPageUiState()
    }*/

    fun getTotalToPay(debitsList: List<Debit>): Double {
        return debitsList
            .filter { it.type == DebitType.Out && it.amount > it.paidAmount }
            .sumOf { it.remainingAmount }
    }

    fun getTotalToBePaid(debitsList: List<Debit>): Double {
        return debitsList
            .filter { it.type == DebitType.In && it.amount > it.paidAmount }
            .sumOf { it.remainingAmount }
    }
}
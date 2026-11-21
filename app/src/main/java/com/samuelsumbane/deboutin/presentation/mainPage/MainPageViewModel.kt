package com.samuelsumbane.deboutin.presentation.mainPage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samuelsumbane.deboutin.domain.entities.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.domain.repository.DebitRepository
import com.samuelsumbane.deboutin.presentation.debitspage.PageState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainPageViewModel(private val repo: DebitRepository) : ViewModel() {

    private val _state = MutableStateFlow(MainPageUiState())
    val homePageUiState = _state.asStateFlow()

    fun getDebits() {
        viewModelScope.launch {
            val debits = repo.getDebits().first()
            println("debits: $debits")
            getTotalToPay(debits)
            getTotalToBePaid(debits)
            updateState { it.copy(pageState = PageState.Data) }
        }
    }

    fun updateState(block: (MainPageUiState) -> MainPageUiState) = _state.update(block)

    fun getTotalToPay(debitsList: List<Debit>) {
        val debitsSum = debitsList
            .filter { it.type == DebitType.Out && it.amount > it.paidAmount }
            .sumOf { it.remainingAmount }
//        updateState { it.copy(totalToPay = debitsSum) }
    }

    fun getTotalToBePaid(debitsList: List<Debit>) {
        val debitsToBePaid = debitsList
            .filter { it.type == DebitType.In && it.amount > it.paidAmount }
            .sumOf { it.remainingAmount }
//        updateState { it.copy(totalToBePaid = debitsToBePaid) }
    }
}
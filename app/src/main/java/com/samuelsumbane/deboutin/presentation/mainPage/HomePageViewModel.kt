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

class HomePageViewModel(private val repo: DebitRepository) : ViewModel() {

    private val _state = MutableStateFlow(MainPageUiState())
    val homePageUiState = _state.asStateFlow()

    fun getDebits() {
        viewModelScope.launch {
            val debits = repo.getDebits().first()
//            getTotalToPay(debits)
//            getTotalToBePaid(debits)
            getTotalValues(debits)
            updateState { it.copy(pageState = PageState.Data) }
        }
    }

    fun updateState(block: (MainPageUiState) -> MainPageUiState) = _state.update(block)


    fun getTotalValues(debits: List<Debit>) {
        val amountToBePay = mutableMapOf<String, Double>()
        val amountToPay = mutableMapOf<String, Double>()

        DebitType.entries.forEach { type ->
            debits
                .filter { it.type == type }
                .sortedByDescending { it.amount }
                .groupBy { it.currency }
                .forEach { (currency, debitList) ->
                    if (type == DebitType.In)
                        amountToBePay[currency] = debitList.sumOf { it.remainingAmount }
                    else
                        amountToPay[currency] = debitList.sumOf { it.remainingAmount }
                }
        }
        updateState { it.copy(
            amountsToPay = amountToPay,
            amountsToBePaid = amountToBePay
        ) }
    }

}
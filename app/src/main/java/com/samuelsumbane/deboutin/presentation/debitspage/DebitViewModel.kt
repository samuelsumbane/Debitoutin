package com.samuelsumbane.deboutin.presentation.debitspage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samuelsumbane.deboutin.domain.model.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.domain.repository.DebitRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

class DebitViewModel(private val repo: DebitRepository) : ViewModel() {
    private val _state = MutableStateFlow(DebitsUiState())
    val debitsUiState = _state.asStateFlow()

    fun updateState(block: (DebitsUiState) -> DebitsUiState) = _state.update(block)

    init {
        viewModelScope.launch {
            getDebits()
        }
    }

     fun onEvent(event: DebitUiEvents) {
        when (event) {
            is DebitUiEvents.OnPayDebit -> pay(event.debit, event.debitAmount)
            is DebitUiEvents.OnDeleteDebit -> deleteDebit(event.debitId)
            is DebitUiEvents.OnFillForm -> fillForm(event.debitType, event.personName, event.debitAmount)
            DebitUiEvents.OnAddDebit -> addDebit()
        }
    }

    suspend fun getDebits() {
        repo.getDebits().collect { debits ->
            println("theDebits: ${debits.last()}")
            updateState {
                it.copy(
                    allDebits = debits,
                    inDebits = debits.filter { it.type == DebitType.In },
                    outDebits = debits.filter { it.type == DebitType.Out }
                )
            }
        }
    }

    private fun pay(debit: Debit, amount: Double) {
        viewModelScope.launch {
            updateState { it.copy(remainingAmountError = "") }
            if (amount > debit.remainingAmount) {
                updateState { it.copy(remainingAmountError = "Amount to pay is greater than remaining amount") }
                return@launch
            }
            if (amount == 0.0) {
                updateState { it.copy(remainingAmountError = "Please enter an amount") }
                return@launch
            }
            repo.changePaidAmount(debit.debitId, amount)
        }
    }

    private fun deleteDebit(debitId: Int) {
        viewModelScope.launch {
            repo.deleteDebit(debitId)
            getDebits()
        }
    }

    private fun fillForm(
        debitType: DebitType? = null,
        personName: String? = null,
        debitAmount: Double? = null,
    ) {
        debitType?.let { debitType -> updateState { it.copy(debitType = debitType) } }
        personName?.let { personName -> updateState { it.copy(personName = personName) } }
        debitAmount?.let { debitAmount -> updateState { it.copy(debitAmount = debitAmount) }}
    }

    private fun addDebit() {
        viewModelScope.launch {
            if (debitsUiState.value.personName.isBlank()) {
                updateState { it.copy(personNameError = "Person name not be empty") }
                return@launch
            }

            if (debitsUiState.value.debitAmount == 0.0) {
                updateState { it.copy(amountError = "Amount should be greater than 0") }
                return@launch
            }

            val currentMillis = System.currentTimeMillis()

            repo.addDebit(
                Debit(
                    debitId = Random.nextInt(),
                    type = debitsUiState.value.debitType,
                    personName = debitsUiState.value.personName,
                    amount = debitsUiState.value.debitAmount,
                    paidAmount = 0.0,
                    remainingAmount = debitsUiState.value.debitAmount,
                    createdAt = currentMillis,
                    modifiedAt = currentMillis
                )
            )

            changeModalVisibility(false)
        }
    }

    fun changeModalVisibility(toVisible: Boolean) {
        updateState {
            it.copy(
                personName = "",
                personNameError = "",
                debitAmount = 0.0,
                amountError = "",
            )
        }
        updateState { it.copy(showModal = toVisible) }
        if (!toVisible) {
            viewModelScope.launch {
                getDebits()
            }
        }
    }

    fun changeSingleDebitModalVisibility(toVisible: Boolean) {
        updateState { it.copy(showModalInSingleDebit = toVisible) }
    }
}

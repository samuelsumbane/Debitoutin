package com.samuelsumbane.deboutin.presentation.debitspage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.samuelsumbane.deboutin.domain.entities.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.domain.repository.DebitRepository
import com.samuelsumbane.deboutin.ui.composables.toastAlert
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DebitViewModel(private val repo: DebitRepository) : ViewModel() {
    private val _state = MutableStateFlow(DebitsUiState())
    val debitsUiState = _state.asStateFlow()

    val descriptionMaxLen = 100
    init {
        viewModelScope.launch {
            repo.getDebits().collect { debits ->
                updateState {
                    it.copy(
                        allDebits = debits,
                        inDebits = debits.filter { debit -> debit.type == DebitType.In },
                        outDebits = debits.filter { debit -> debit.type == DebitType.Out },
                        pageStae = PageState.Data
                    )

                }
            }
        }
    }

    fun updateState(block: (DebitsUiState) -> DebitsUiState) = _state.update(block)

     fun onEvent(event: DebitUiEvents) {
        when (event) {
            is DebitUiEvents.OnPayDebit -> pay(event.debit, event.debitAmount)
            is DebitUiEvents.OnDeleteDebit -> deleteDebit(event.debit)
            is DebitUiEvents.OnFillForm -> fillForm(event.debitType, event.personName, event.debitAmount, event.phoneNumber, event.description)
            DebitUiEvents.OnAddDebit -> addDebit()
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

            repo.changePaidAmount(debit.id, amount + debit.paidAmount, remainingAmount = debit.remainingAmount - amount)
            changeSingleDebitModalVisibility(false)

            debitsUiState.value.actualDebit?.let { debit ->
                setSingleDebit(
                    debit.copy(
                        paidAmount = amount + debit.paidAmount,
                        remainingAmount = debit.remainingAmount - amount,
                        modifiedAt = System.currentTimeMillis()
                    )
                )
            }

            setToastText("Pagamento recebido")
        }
    }

    private fun deleteDebit(debit: Debit) {
        viewModelScope.launch {
            repo.deleteDebit(debit)
        }
    }

    fun changeContentTab(newIndex: Int) {
        updateState { it.copy(selectedTabIndex = newIndex) }
    }

    private fun fillForm(
        debitType: DebitType? = null,
        personName: String? = null,
        debitAmount: Double? = null,
        phoneNumber: String? = null,
        description: String? = null
    ) {
        debitType?.let { debitType -> updateState { it.copy(debitType = debitType) } }
        personName?.let { personName -> updateState { it.copy(personName = personName) } }
        debitAmount?.let { debitAmount -> updateState { it.copy(debitAmount = debitAmount) }}
        phoneNumber?.let { phoneNumber -> updateState { it.copy(phoneNumber = phoneNumber) }}
        description?.let { description ->
            if (debitsUiState.value.descriptionLen < descriptionMaxLen) {
                updateState {
                    it.copy(
                        description = description,
                        descriptionLen = description.length
                    )
                }
            }
        }
    }

    private fun addDebit() {
        viewModelScope.launch {
            if (debitsUiState.value.personName.isBlank()) {
                updateState { it.copy(personNameError = "Person name not be empty") }
                return@launch
            }

            if (debitsUiState.value.debitAmount == 0.0) {
                updateState { it.copy(amountError = "Please, enter a amount") }
                return@launch
            }

            val currentMillis = System.currentTimeMillis()

            repo.addDebit(
                Debit(
                    type = debitsUiState.value.debitType,
                    personName = debitsUiState.value.personName,
                    phoneNumber = debitsUiState.value.phoneNumber,
                    amount = debitsUiState.value.debitAmount,
                    paidAmount = 0.0,
                    remainingAmount = debitsUiState.value.debitAmount,
                    description = debitsUiState.value.description,
                    createdAt = currentMillis,
                    modifiedAt = currentMillis
                )
            )

            changeModalVisibility(false)

            setToastText("Debit added successfully")
        }
    }

    fun changeModalVisibility(toVisible: Boolean) {
        updateState {
            it.copy(
                personName = "",
                personNameError = "",
                debitAmount = 0.0,
                amountError = "",
                phoneNumber = "",
                description = ""
            )
        }
        updateState { it.copy(showModal = toVisible) }
    }

    fun changeSingleDebitModalVisibility(toVisible: Boolean) {
        updateState { it.copy(showModalInSingleDebit = toVisible) }
    }

    fun setToastText(text: String) {
        updateState { it.copy(toastText = text) }
    }

    fun setSingleDebit(debit: Debit) {
        updateState {
            it.copy(actualDebit = debit)
        }
    }
}

package com.samuelsumbane.deboutin.presentation.debitspage

import com.samuelsumbane.deboutin.domain.entities.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType

data class DebitsUiState(
    val allDebits: List<Debit> = emptyList(),
    val inDebits: List<Debit> = emptyList(),
    val outDebits: List<Debit> = emptyList(),
    val remainingAmountError: String = "",
    val debitType: DebitType = DebitType.In,
    val selectedTabIndex: Int = 0,
    val personName: String = "",
    val debitAmount: Double = 0.0,
    val personNameError: String = "",
    val amountError: String = "",
    val phoneNumber: String = "",
    val description: String = "",
    val descriptionLen: Int = 0,
    val showModal: Boolean = false,
    val showModalInSingleDebit: Boolean = false,
    val toastText: String = "",
    val pageStae: PageState = PageState.Loading,
    val actualDebit: Debit? = null
)

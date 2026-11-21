package com.samuelsumbane.deboutin.presentation.debitspage

import com.samuelsumbane.deboutin.R
import com.samuelsumbane.deboutin.domain.entities.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType

data class DebitsUiState(
    val allDebits: List<Debit> = emptyList(),
    val inDebits: List<Debit> = emptyList(),
    val outDebits: List<Debit> = emptyList(),
    val remainingAmountError: Int? = null,
    val debitType: DebitType = DebitType.In,
    val selectedTabIndex: Int = 0,
    val personName: String = "",
    val currency: String = "",
    val debitAmount: Double = 0.0,
    val personNameError: Int? = null,
    val amountError: Int? = null,
    val phoneNumber: String = "",
    val description: String = "",
    val descriptionLen: Int = 0,
    val showModal: Boolean = false,
    val showModalInSingleDebit: Boolean = false,
    val toastCode: Int = 0,
    val pageStae: PageState = PageState.Loading,
    val actualDebit: Debit? = null,
    val showDebitsPageOptions: Boolean = false,
    val showSortDebitsOptions: Boolean = false,
//    val sortDebitsOption: Int = 0,
)
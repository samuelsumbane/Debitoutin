package com.samuelsumbane.deboutin.presentation.debitspage

import com.samuelsumbane.deboutin.domain.entities.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType

sealed interface DebitUiEvents {
    data class OnPayDebit(val debit: Debit, val debitAmount: Double) : DebitUiEvents
    data class OnDeleteDebit(val debit: Debit) : DebitUiEvents
    data class OnFillForm(
        val debitType: DebitType? = null,
        val currency: String? = null,
        val selectedTabIndex: Int? = null,
        val personName: String? = null,
        val debitAmount: Double? = null,
        val phoneNumber: String? = null,
        val description: String? = null
    ) : DebitUiEvents
    data object OnAddDebit : DebitUiEvents
}
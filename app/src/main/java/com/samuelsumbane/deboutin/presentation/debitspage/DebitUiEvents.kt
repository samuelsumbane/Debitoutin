package com.samuelsumbane.deboutin.presentation.debitspage

import com.samuelsumbane.deboutin.domain.model.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType

sealed interface DebitUiEvents {
    data class OnPayDebit(val debit: Debit, val debitAmount: Double) : DebitUiEvents
    data class OnDeleteDebit(val debitId: Int) : DebitUiEvents
    data class OnFillForm(
        val debitType: DebitType? = null,
        val personName: String? = null,
        val debitAmount: Double? = null
    ) : DebitUiEvents
    data object OnAddDebit : DebitUiEvents
}
package com.samuelsumbane.deboutin.presentation.debitspage

sealed interface DebitUiEvents {
    data class OnPayDebit(val debitId: Int, val debitAmount: Double) : DebitUiEvents
    data class OnDeleteDebit(val debitId: Int) : DebitUiEvents
}
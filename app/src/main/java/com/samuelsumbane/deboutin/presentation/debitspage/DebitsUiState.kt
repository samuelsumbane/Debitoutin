package com.samuelsumbane.deboutin.presentation.debitspage

import com.samuelsumbane.deboutin.domain.model.Debit

data class DebitsUiState(
    val allDebits: List<Debit> = emptyList(),
    val inDebits: List<Debit> = emptyList(),
    val outDebits: List<Debit> = emptyList(),
)

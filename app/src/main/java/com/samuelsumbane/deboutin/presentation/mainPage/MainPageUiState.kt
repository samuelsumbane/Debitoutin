package com.samuelsumbane.deboutin.presentation.mainPage

import com.samuelsumbane.deboutin.presentation.debitspage.PageState

data class MainPageUiState(
    val amountsToPay: Map<String, Double> = emptyMap(),
    val amountsToBePaid: Map<String, Double> = emptyMap(),
    val pageState: PageState = PageState.Loading,
)

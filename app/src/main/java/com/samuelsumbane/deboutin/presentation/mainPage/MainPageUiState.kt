package com.samuelsumbane.deboutin.presentation.mainPage

import com.samuelsumbane.deboutin.presentation.debitspage.PageState

data class MainPageUiState(
    val totalToPay: Double = 0.0,
    val totalToBePaid: Double = 0.0,
    val pageState: PageState = PageState.Loading,
)

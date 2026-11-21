package com.samuelsumbane.deboutin.presentation.mainPage

import com.samuelsumbane.deboutin.presentation.debitspage.PageState

data class MainPageUiState(
    val fTotalAmountToPay: Double = 0.0,
    val sTotalAmountToPay: Double = 0.0,
    val tTotalAmountToPay: Double = 0.0,

    val fTotalAmountToBePaid: Double = 0.0,
    val sTotalAmountToBePaid: Double = 0.0,
    val tTotalAmountToBePaid: Double = 0.0,
    val pageState: PageState = PageState.Loading,
)

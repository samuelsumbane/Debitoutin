package com.samuelsumbane.deboutin.presentation.debitspage

sealed class PageState {
    data object Loading : PageState()
    data object Data : PageState()
}
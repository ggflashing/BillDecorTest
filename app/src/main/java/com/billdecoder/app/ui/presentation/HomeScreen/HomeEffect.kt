package com.billdecoder.app.ui.presentation.HomeScreen

sealed interface HomeEffect {

    data object NavigateToScanner : HomeEffect

    data object NavigateToBills : HomeEffect

    data object NavigateToDisputes : HomeEffect

    data object NavigateToProfile : HomeEffect

    data class NavigateToBill(
        val billId: String
    ) : HomeEffect
}
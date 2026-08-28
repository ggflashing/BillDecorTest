package com.billdecoder.app.ui.presentation.MyBallsScreen

sealed interface BillsEffect {

    data object NavigateBack : BillsEffect

    data class NavigateToBill(
        val billId: String
    ) : BillsEffect
}
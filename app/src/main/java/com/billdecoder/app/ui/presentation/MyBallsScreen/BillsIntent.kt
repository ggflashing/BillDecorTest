package com.billdecoder.app.ui.presentation.MyBallsScreen

sealed interface BillsIntent {

    data object ScreenStarted : BillsIntent

    data class FilterSelected(
        val filter: BillsFilter
    ) : BillsIntent

    data class BillClicked(
        val billId: String
    ) : BillsIntent

    data object BackClicked : BillsIntent
}
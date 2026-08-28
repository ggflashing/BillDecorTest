package com.billdecoder.app.ui.presentation.HomeScreen

sealed interface HomeIntent {

    data object ScreenStarted : HomeIntent

    data object ScanBillClicked : HomeIntent

    data object BillsClicked : HomeIntent

    data object DisputesClicked : HomeIntent

    data object ProfileClicked : HomeIntent

    data class BillClicked(
        val billId: String
    ) : HomeIntent
}
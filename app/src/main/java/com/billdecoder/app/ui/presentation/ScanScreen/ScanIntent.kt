package com.billdecoder.app.ui.presentation.ScanScreen

sealed interface ScanIntent {

    data object BackClicked : ScanIntent

    data class BillCaptured(
        val source: String
    ) : ScanIntent
}

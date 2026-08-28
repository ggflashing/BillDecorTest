package com.billdecoder.app.ui.presentation.ScanScreen

sealed interface ScanEffect {

    data object NavigateBack : ScanEffect

    data class NavigateToResult(
        val billId: String
    ) : ScanEffect
}

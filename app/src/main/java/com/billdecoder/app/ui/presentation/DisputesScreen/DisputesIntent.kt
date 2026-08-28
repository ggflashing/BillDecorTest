package com.billdecoder.app.ui.presentation.DisputesScreen

sealed interface DisputesIntent {

    data object ScreenStarted : DisputesIntent

    data class DisputeClicked(
        val disputeId: String
    ) : DisputesIntent

    data object BackClicked : DisputesIntent
}
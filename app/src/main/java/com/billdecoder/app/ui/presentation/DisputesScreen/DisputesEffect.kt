package com.billdecoder.app.ui.presentation.DisputesScreen

sealed interface DisputesEffect {

    data object NavigateBack : DisputesEffect

    data class NavigateToDispute(
        val disputeId: String
    ) : DisputesEffect
}
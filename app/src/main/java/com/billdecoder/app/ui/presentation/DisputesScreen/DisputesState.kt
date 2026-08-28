package com.billdecoder.app.ui.presentation.DisputesScreen

data class DisputesState(
    val isLoading: Boolean = false,
    val disputes: List<DisputeUiModel> = emptyList(),
    val errorMessage: String? = null
)

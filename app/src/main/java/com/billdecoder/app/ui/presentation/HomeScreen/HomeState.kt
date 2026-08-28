package com.billdecoder.app.ui.presentation.HomeScreen


import com.billdecoder.app.ui.components.BillCardUiModel

data class HomeState(
    val isLoading: Boolean = false,
    val totalSaved: String = "$0",
    val billsAnalyzed: Int = 0,
    val flagsFound: Int = 0,
    val openDisputes: Int = 0,
    val recentBills: List<BillCardUiModel> = emptyList(),
    val errorMessage: String? = null
)

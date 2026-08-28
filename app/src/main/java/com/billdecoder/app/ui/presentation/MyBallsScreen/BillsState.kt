package com.billdecoder.app.ui.presentation.MyBallsScreen

import com.billdecoder.app.ui.components.BillCardUiModel

data class BillsState(
    val isLoading: Boolean = false,
    val bills: List<BillCardUiModel> = emptyList(),
    val selectedFilter: BillsFilter = BillsFilter.ALL,
    val errorMessage: String? = null
)

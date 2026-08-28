package com.billdecoder.app.ui.components

data class BillCardUiModel(
    val id: String,
    val providerName: String,
    val date: String,
    val amount: String,
    val status: BillStatusUi
)

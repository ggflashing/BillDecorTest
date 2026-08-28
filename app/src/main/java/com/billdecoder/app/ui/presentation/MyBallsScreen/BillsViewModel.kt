package com.billdecoder.app.ui.presentation.MyBallsScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.billdecoder.app.ui.components.BillCardUiModel
import com.billdecoder.app.ui.components.BillStatusUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel экрана My Bills. Данные пока моковые — domain/data слои для
 * счетов ещё пустые (см. BillRepositoryDomain).
 */
@HiltViewModel
class BillsViewModel @Inject constructor() : ViewModel() {

    private val allBills = listOf(
        BillCardUiModel("0", "Dr. James Wilson", "Mar 15 · Specialist", "$380", BillStatusUi.OVERCHARGED),
        BillCardUiModel("1", "City Medical Lab", "Mar 8 · Lab", "$127", BillStatusUi.CLEAR),
        BillCardUiModel("2", "Memorial Hospital", "Mar 8 · Lab", "$2,840", BillStatusUi.OVERCHARGED),
        BillCardUiModel("3", "Dr. Sarah Chen", "Mar 8 · Lab", "$95", BillStatusUi.CLEAR),
        BillCardUiModel("4", "QuickCare Urgent", "Mar 8 · Lab", "$220", BillStatusUi.DISPUTED)
    )

    private val _state = MutableStateFlow(BillsState())
    val state = _state.asStateFlow()

    private val _effect = Channel<BillsEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun onIntent(intent: BillsIntent) {
        when (intent) {
            BillsIntent.ScreenStarted -> loadBills(_state.value.selectedFilter)
            is BillsIntent.FilterSelected -> loadBills(intent.filter)
            is BillsIntent.BillClicked -> sendEffect(BillsEffect.NavigateToBill(intent.billId))
            BillsIntent.BackClicked -> sendEffect(BillsEffect.NavigateBack)
        }
    }

    private fun loadBills(filter: BillsFilter) {
        val filtered = when (filter) {
            BillsFilter.ALL -> allBills
            BillsFilter.FLAGGED -> allBills.filter { it.status == BillStatusUi.OVERCHARGED }
            BillsFilter.CLEARED -> allBills.filter { it.status == BillStatusUi.CLEAR }
            BillsFilter.DISPUTED -> allBills.filter { it.status == BillStatusUi.DISPUTED }
        }
        _state.update { it.copy(isLoading = false, bills = filtered, selectedFilter = filter) }
    }

    private fun sendEffect(effect: BillsEffect) {
        viewModelScope.launch { _effect.send(effect) }
    }
}

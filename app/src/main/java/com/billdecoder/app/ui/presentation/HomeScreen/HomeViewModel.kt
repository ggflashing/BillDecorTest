package com.billdecoder.app.ui.presentation.HomeScreen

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


@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state = _state.asStateFlow()

    private val _effect = Channel<HomeEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun onIntent(intent: HomeIntent) {
        when (intent) {
            HomeIntent.ScreenStarted -> loadHome()
            HomeIntent.ScanBillClicked -> sendEffect(HomeEffect.NavigateToScanner)
            HomeIntent.BillsClicked -> sendEffect(HomeEffect.NavigateToBills)
            HomeIntent.DisputesClicked -> sendEffect(HomeEffect.NavigateToDisputes)
            HomeIntent.ProfileClicked -> sendEffect(HomeEffect.NavigateToProfile)
            is HomeIntent.BillClicked -> sendEffect(HomeEffect.NavigateToBill(intent.billId))
        }
    }

    private fun loadHome() {
        _state.update {
            it.copy(
                isLoading = false,
                totalSaved = "$1,240",
                billsAnalyzed = 8,
                flagsFound = 3,
                openDisputes = 1,
                recentBills = listOf(
                    BillCardUiModel(
                        id = "1",
                        providerName = "Dr. James Wilson",
                        date = "Mar 15",
                        amount = "$380",
                        status = BillStatusUi.OVERCHARGED
                    ),
                    BillCardUiModel(
                        id = "2",
                        providerName = "City Medical Lab",
                        date = "Mar 8",
                        amount = "$127",
                        status = BillStatusUi.CLEAR
                    )
                )
            )
        }
    }

    private fun sendEffect(effect: HomeEffect) {
        viewModelScope.launch { _effect.send(effect) }
    }
}

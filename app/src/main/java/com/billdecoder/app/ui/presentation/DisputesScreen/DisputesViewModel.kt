package com.billdecoder.app.ui.presentation.DisputesScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class DisputesViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(DisputesState())
    val state = _state.asStateFlow()

    private val _effect = Channel<DisputesEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun onIntent(intent: DisputesIntent) {
        when (intent) {
            DisputesIntent.ScreenStarted -> loadDisputes()
            is DisputesIntent.DisputeClicked -> sendEffect(DisputesEffect.NavigateToDispute(intent.disputeId))
            DisputesIntent.BackClicked -> sendEffect(DisputesEffect.NavigateBack)
        }
    }

    private fun loadDisputes() {
        _state.update {
            it.copy(
                isLoading = false,
                disputes = listOf(
                    DisputeUiModel("D–2024–001", "Dr. James Wilson · CPT 99215", "$285 disputed", "Dispute filed", "Mar 16"),
                    DisputeUiModel("D–2024–002", "QuickCare Urgent · CPT 99284", "Resolved · $180 recovered", "Resolved", "Mar 2"),
                    DisputeUiModel("D–2024–003", "Memorial Hospital · CPT 99285", "Resolved · $420 recovered", "Resolved", "Feb 20")
                )
            )
        }
    }

    private fun sendEffect(effect: DisputesEffect) {
        viewModelScope.launch { _effect.send(effect) }
    }
}

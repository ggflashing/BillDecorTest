package com.billdecoder.app.ui.presentation.ScanScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel экрана Scan. Реального анализа счёта пока нет (domain/data
 * слои пустые, backend/Supabase не подключён) — используется demo-навигация
 * в Result, как и было заявлено в README проекта.
 */
@HiltViewModel
class ScanViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(ScanState())
    val state = _state.asStateFlow()

    private val _effect = Channel<ScanEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun onIntent(intent: ScanIntent) {
        when (intent) {
            ScanIntent.BackClicked -> sendEffect(ScanEffect.NavigateBack)
            is ScanIntent.BillCaptured -> sendEffect(ScanEffect.NavigateToResult(intent.source))
        }
    }

    private fun sendEffect(effect: ScanEffect) {
        viewModelScope.launch { _effect.send(effect) }
    }
}

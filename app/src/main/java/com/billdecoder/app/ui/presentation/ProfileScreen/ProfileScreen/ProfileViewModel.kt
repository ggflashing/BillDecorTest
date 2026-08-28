package com.billdecoder.app.ui.presentation.ProfileScreen.ProfileScreen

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
 * ViewModel экрана Profile. Данные пока моковые (значения по умолчанию из
 * ProfileState) — domain/data слои для профиля ещё не реализованы.
 */
@HiltViewModel
class ProfileViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(ProfileState())
    val state = _state.asStateFlow()

    private val _effect = Channel<ProfileEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun onIntent(intent: ProfileIntent) {
        when (intent) {
            ProfileIntent.ScreenStarted -> Unit
            ProfileIntent.InsuranceClicked -> sendEffect(ProfileEffect.NavigateToInsurance)
            ProfileIntent.NotificationsClicked -> sendEffect(ProfileEffect.NavigateToNotifications)
            ProfileIntent.PrivacyClicked -> sendEffect(ProfileEffect.NavigateToPrivacy)
            ProfileIntent.HelpClicked -> sendEffect(ProfileEffect.NavigateToHelp)
            ProfileIntent.AnonymousReportClicked -> sendEffect(ProfileEffect.NavigateToAnonymousReport)
            ProfileIntent.SignOutClicked -> sendEffect(ProfileEffect.SignedOut)
            ProfileIntent.BackClicked -> sendEffect(ProfileEffect.NavigateBack)
        }
    }

    private fun sendEffect(effect: ProfileEffect) {
        viewModelScope.launch { _effect.send(effect) }
    }
}

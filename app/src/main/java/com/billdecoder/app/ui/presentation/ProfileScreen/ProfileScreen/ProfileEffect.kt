package com.billdecoder.app.ui.presentation.ProfileScreen.ProfileScreen

sealed interface ProfileEffect {

    data object NavigateBack : ProfileEffect

    data object NavigateToInsurance : ProfileEffect

    data object NavigateToNotifications : ProfileEffect

    data object NavigateToPrivacy : ProfileEffect

    data object NavigateToHelp : ProfileEffect

    data object NavigateToAnonymousReport : ProfileEffect

    data object SignedOut : ProfileEffect
}
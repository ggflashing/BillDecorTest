package com.billdecoder.app.ui.presentation.ProfileScreen.ProfileScreen

sealed interface ProfileIntent {

    data object ScreenStarted : ProfileIntent

    data object InsuranceClicked : ProfileIntent

    data object NotificationsClicked : ProfileIntent

    data object PrivacyClicked : ProfileIntent

    data object HelpClicked : ProfileIntent

    data object AnonymousReportClicked : ProfileIntent

    data object SignOutClicked : ProfileIntent

    data object BackClicked : ProfileIntent
}
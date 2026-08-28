package com.billdecoder.app.ui.presentation.ProfileScreen.ProfileScreen

data class ProfileState(val isLoading:Boolean=false,val name:String="Sarah Johnson",val email:String="sarah@example.com",val preferredLanguage:String="English",val errorMessage:String?=null)

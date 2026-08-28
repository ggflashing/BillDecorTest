package com.billdecoder.app.ui.presentation.ProfileScreen.ProfileScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.billdecoder.app.ui.components.BottomBar
import com.billdecoder.app.ui.theme.*

@Composable
fun ProfileScreen(
    onBack: () -> Unit,
    onOpenHome: () -> Unit,
    onOpenBills: () -> Unit,
    onOpenDisputes: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when (effect) {
                ProfileEffect.NavigateBack -> onBack()
                ProfileEffect.SignedOut -> onBack()
                ProfileEffect.NavigateToInsurance,
                ProfileEffect.NavigateToNotifications,
                ProfileEffect.NavigateToPrivacy,
                ProfileEffect.NavigateToHelp,
                ProfileEffect.NavigateToAnonymousReport -> Unit
            }
        }
    }

    LaunchedEffect(Unit) { viewModel.onIntent(ProfileIntent.ScreenStarted) }

    Scaffold(bottomBar = {
        Surface(color = Color.White, shadowElevation = 2.dp) {
            BottomBar(
                "Profile",
                onHome = onOpenHome,
                onBills = onOpenBills,
                onDisputes = onOpenDisputes,
                onProfile = {}
            )
        }
    }) { pad ->
        Column(
            Modifier
                .fillMaxSize()
                .background(Cream)
                .padding(pad)
                .verticalScroll(rememberScrollState())
        ) {
            Column(
                Modifier.fillMaxWidth().background(Navy).padding(top = 34.dp, bottom = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(Modifier.size(56.dp).background(Color(0xFF2864D8), CircleShape), contentAlignment = Alignment.Center) {
                    Text("SJ", color = Color.White, fontWeight = FontWeight.Bold)
                }
                Text(state.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text("Medicare Advantage · Humana Gold Plus", color = Color(0xFF99A8BC), fontSize = 9.sp)
                Surface(color = Blue, shape = RoundedCornerShape(12.dp)) {
                    Text("PRO", color = Color.White, fontSize = 8.sp, modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp))
                }
            }
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(Color.White),
                modifier = Modifier.padding(horizontal = 16.dp).offset(y = (-12).dp)
            ) {
                Row(Modifier.fillMaxWidth().padding(15.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
                    Stat("8", "Bills"); Stat("3", "Flags"); Stat("$1,240", "Saved")
                }
            }
            Spacer(Modifier.height(2.dp))
            Card(shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(Color.White), modifier = Modifier.padding(horizontal = 16.dp)) {
                ProfileItem(Icons.Outlined.Shield, "Insurance Details") { viewModel.onIntent(ProfileIntent.InsuranceClicked) }
                ProfileItem(Icons.Outlined.Notifications, "Notification Preferences") { viewModel.onIntent(ProfileIntent.NotificationsClicked) }
                ProfileItem(Icons.Outlined.Lock, "Privacy & Data") { viewModel.onIntent(ProfileIntent.PrivacyClicked) }
                ProfileItem(Icons.Outlined.BarChart, "Share Anonymous Report") { viewModel.onIntent(ProfileIntent.AnonymousReportClicked) }
                ProfileItem(Icons.Outlined.HelpOutline, "Help & Support") { viewModel.onIntent(ProfileIntent.HelpClicked) }
                ProfileItem(Icons.Outlined.Logout, "Sign Out", red = true) { viewModel.onIntent(ProfileIntent.SignOutClicked) }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun Stat(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Text(label, color = Muted, fontSize = 9.sp)
    }
}

@Composable
private fun ProfileItem(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String, red: Boolean = false, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = if (red) Red else TextDark, modifier = Modifier.size(18.dp))
        Text(text, color = if (red) Red else TextDark, fontSize = 11.sp, modifier = Modifier.padding(start = 12.dp).weight(1f))
        Text("›", color = Muted, fontSize = 18.sp)
    }
}

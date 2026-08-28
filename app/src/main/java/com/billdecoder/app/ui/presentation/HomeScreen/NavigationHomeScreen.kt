package com.billdecoder.app.ui.presentation.HomeScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.billdecoder.app.ui.components.BillCardUiModel
import com.billdecoder.app.ui.components.BillStatusUi
import com.billdecoder.app.ui.components.BottomBar
import com.billdecoder.app.ui.theme.Blue
import com.billdecoder.app.ui.theme.Green
import com.billdecoder.app.ui.theme.Muted
import com.billdecoder.app.ui.theme.Navy
import com.billdecoder.app.ui.theme.NavyCard
import com.billdecoder.app.ui.theme.Orange
import com.billdecoder.app.ui.theme.Red

@Composable
fun HomeScreen(
    onScanBill: () -> Unit,
    onOpenBills: () -> Unit,
    onOpenDisputes: () -> Unit,
    onOpenProfile: () -> Unit,
    onBillClick: (String) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when (effect) {
                HomeEffect.NavigateToScanner -> onScanBill()
                HomeEffect.NavigateToBills -> onOpenBills()
                HomeEffect.NavigateToDisputes -> onOpenDisputes()
                HomeEffect.NavigateToProfile -> onOpenProfile()
                is HomeEffect.NavigateToBill -> onBillClick(effect.billId)
            }
        }
    }

    LaunchedEffect(Unit) { viewModel.onIntent(HomeIntent.ScreenStarted) }

    Scaffold(
        containerColor = Navy,
        bottomBar = {
            Surface(color = Color.White, shadowElevation = 2.dp) {
                BottomBar(
                    selected = "Home",
                    onHome = {},
                    onBills = { viewModel.onIntent(HomeIntent.BillsClicked) },
                    onDisputes = { viewModel.onIntent(HomeIntent.DisputesClicked) },
                    onProfile = { viewModel.onIntent(HomeIntent.ProfileClicked) }
                )
            }
        }
    ) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Navy)
                .padding(pad)
                .padding(horizontal = 8.dp)
        ) {
            Text(
                "Good morning, Sarah",
                color = Color(0xFFB5BFCE),
                fontSize = 10.sp,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(Modifier.height(10.dp))

            Card(
                shape = RoundedCornerShape(15.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(105.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Total Saved", color = Muted, fontSize = 10.sp)
                    Text(
                        state.totalSaved,
                        color = Green,
                        fontSize = 29.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 1.dp)
                    )
                    Text(
                        "across ${state.billsAnalyzed} bills analyzed",
                        color = Muted,
                        fontSize = 9.sp
                    )
                }
            }

            Spacer(Modifier.height(11.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    "⚑ ${state.flagsFound} Flags Found",
                    color = Red,
                    fontSize = 9.sp
                )
                Surface(
                    color = Color(0xFFFFF3D8),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        "◷ ${state.openDisputes} Dispute Open",
                        color = Color(0xFFB47D00),
                        fontSize = 9.sp,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(Modifier.height(17.dp))

            Text("QUICK SCAN", color = Color(0xFF8290A2), fontSize = 8.sp)

            Spacer(Modifier.height(6.dp))

            Card(
                onClick = { viewModel.onIntent(HomeIntent.ScanBillClicked) },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = NavyCard),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(123.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        Icons.Outlined.CameraAlt,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.width(32.dp).height(32.dp)
                    )
                    Text(
                        "Scan Your Bill",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                    Text(
                        "Photo, PDF, or EOB document",
                        color = Color(0xFF8295AD),
                        fontSize = 9.sp,
                        modifier = Modifier.padding(top = 5.dp)
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(Modifier.width(3.dp).weight(1f))
                Text("OR", color = Color(0xFF7C889A), fontSize = 8.sp)
                Spacer(Modifier.width(3.dp).weight(1f))
            }

            Text(
                "Enter codes manually  ›",
                color = Blue,
                fontSize = 10.sp,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 9.dp)
            )

            Spacer(Modifier.height(15.dp))

            Text("RECENT BILLS", color = Color(0xFF8290A2), fontSize = 8.sp)

            Spacer(Modifier.height(6.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(state.recentBills, key = { it.id }) { bill ->
                    HomeBill(bill) {
                        viewModel.onIntent(HomeIntent.BillClicked(bill.id))
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeBill(
    bill: BillCardUiModel,
    onClick: () -> Unit
) {
    val statusColor = when (bill.status) {
        BillStatusUi.CLEAR -> Green
        BillStatusUi.OVERCHARGED -> Red
        BillStatusUi.CONFUSING -> Orange
        BillStatusUi.DISPUTED -> Orange
    }

    val statusText = when (bill.status) {
        BillStatusUi.CLEAR -> "✓ All clear"
        BillStatusUi.OVERCHARGED -> "⚠ 1 Flag"
        BillStatusUi.CONFUSING -> "? Unclear"
        BillStatusUi.DISPUTED -> "◷ Disputed"
    }

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(13.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier
            .width(160.dp)
            .height(76.dp)
    ) {
        Row(Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .width(3.dp)
                    .fillMaxSize()
                    .background(statusColor)
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 9.dp, vertical = 8.dp)
            ) {
                Text(
                    bill.providerName,
                    color = Color(0xFF1C2430),
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp,
                    maxLines = 1
                )
                Text(bill.date, color = Muted, fontSize = 8.sp)
                Spacer(Modifier.weight(1f))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(statusText, color = statusColor, fontSize = 8.sp)
                    Text(
                        bill.amount,
                        color = Color(0xFF1C2430),
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp
                    )
                }
            }
        }
    }
}

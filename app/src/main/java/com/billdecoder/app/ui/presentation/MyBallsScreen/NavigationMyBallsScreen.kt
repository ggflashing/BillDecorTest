package com.billdecoder.app.ui.presentation.MyBallsScreen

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.billdecoder.app.ui.theme.Cream
import com.billdecoder.app.ui.theme.Green
import com.billdecoder.app.ui.theme.Muted
import com.billdecoder.app.ui.theme.Red
import com.billdecoder.app.ui.theme.TextDark
import com.billdecoder.app.ui.theme.Orange

@Composable
fun BillsScreen(
    onBack: () -> Unit,
    onBillClick: (String) -> Unit,
    onOpenHome: () -> Unit,
    onOpenDisputes: () -> Unit,
    onOpenProfile: () -> Unit,
    viewModel: BillsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when (effect) {
                BillsEffect.NavigateBack -> onBack()
                is BillsEffect.NavigateToBill -> onBillClick(effect.billId)
            }
        }
    }

    LaunchedEffect(Unit) { viewModel.onIntent(BillsIntent.ScreenStarted) }

    Scaffold(
        containerColor = Cream,
        bottomBar = {
            Surface(color = Color.White, shadowElevation = 2.dp) {
                BottomBar(
                    selected = "My Bills",
                    onHome = onOpenHome,
                    onBills = {},
                    onDisputes = onOpenDisputes,
                    onProfile = onOpenProfile
                )
            }
        }
    ) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Cream)
                .padding(pad)
                .padding(horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 7.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "My Bills",
                    color = TextDark,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )
                Icon(
                    Icons.Outlined.Tune,
                    contentDescription = "Filters",
                    tint = TextDark,
                    modifier = Modifier.size(24.dp)
                )
            }

            Text(
                "Check before your visit",
                color = TextDark,
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 11.dp, bottom = 8.dp)
            )

            ProviderReportCard()

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 9.dp),
                horizontalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                BillsFilter.values().forEach { filter ->
                    FilterChip(
                        selected = state.selectedFilter == filter,
                        onClick = { viewModel.onIntent(BillsIntent.FilterSelected(filter)) },
                        label = {
                            Text(
                                filter.name.lowercase().replaceFirstChar { it.uppercase() },
                                fontSize = 11.sp
                            )
                        },
                        shape = RoundedCornerShape(18.dp)
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                items(state.bills, key = { it.id }) { bill ->
                    BillRow(bill) {
                        viewModel.onIntent(BillsIntent.BillClicked(bill.id))
                    }
                }
                item { Spacer(Modifier.height(5.dp)) }
            }
        }
    }
}

@Composable
private fun ProviderReportCard() {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(12.dp)) {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                placeholder = {
                    Text(
                        "Doctor name or clinic...",
                        color = Color(0xFF9EA4AB),
                        fontSize = 12.sp
                    )
                },
                modifier = Modifier.fillMaxWidth().height(46.dp),
                singleLine = true,
                shape = RoundedCornerShape(9.dp)
            )

            Row(
                modifier = Modifier.padding(top = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    modifier = Modifier.size(36.dp),
                    shape = CircleShape,
                    color = Color(0xFF1E4776)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            "JW",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Column(Modifier.padding(start = 10.dp)) {
                    Text("Dr. James Wilson", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text("Family Medicine · Miami, FL", color = Muted, fontSize = 10.sp)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                ScoreBox(
                    "Billing score",
                    "⚠ 61/100",
                    Color(0xFFFCEFD1),
                    valueColor = Color(0xFFB4670E),
                    modifier = Modifier.weight(1f)
                )
                ScoreBox(
                    "Avg\ncharge",
                    "$310",
                    Color(0xFFF3F3F3),
                    modifier = Modifier.weight(1f)
                )
                ScoreBox(
                    "Medicare\nrate",
                    "$95",
                    Color(0xFFF3F3F3),
                    modifier = Modifier.weight(1f)
                )
            }

            Text(
                "⚠  This provider bills at the highest complexity level in 94% of visits.\n     Specialty average: 18%.",
                color = Color(0xFF8C6A39),
                fontSize = 10.sp,
                lineHeight = 14.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp)
                    .background(Color(0xFFFFF4E0), RoundedCornerShape(8.dp))
                    .padding(9.dp)
                    .padding(top = 1.dp)
            )

            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth().height(38.dp).padding(top = 10.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp),
                shape = RoundedCornerShape(7.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE4F1FC),
                    contentColor = Blue
                )
            ) {
                Text("See full report  ›", fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun ScoreBox(
    title: String,
    value: String,
    background: Color,
    valueColor: Color = TextDark,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(background, RoundedCornerShape(9.dp))
            .padding(horizontal = 8.dp, vertical = 7.dp)
    ) {
        Text(title, color = Muted, fontSize = 8.sp, lineHeight = 10.sp)
        Text(
            value,
            color = valueColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 1.dp)
        )
    }
}

@Composable
private fun BillRow(
    bill: BillCardUiModel,
    onClick: () -> Unit
) {
    val statusText: String
    val statusColor: Color

    when (bill.status) {
        BillStatusUi.CLEAR -> {
            statusText = "✓ Cleared"
            statusColor = Green
        }
        BillStatusUi.OVERCHARGED -> {
            statusText = "⚠ Flagged"
            statusColor = Red
        }
        BillStatusUi.CONFUSING -> {
            statusText = "? Unclear"
            statusColor = Orange
        }
        BillStatusUi.DISPUTED -> {
            statusText = "✎ Disputed"
            statusColor = Orange
        }
    }

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(13.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth().height(68.dp)
    ) {
        Row(Modifier.fillMaxSize()) {
            // Colored status stripe — same logic as the Recent Bills cards on Home
            // (green = cleared, red = flagged, orange = unclear/disputed).
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxSize()
                    .background(statusColor)
            )
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 13.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        bill.providerName,
                        color = TextDark,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                    Text(bill.date, color = Muted, fontSize = 10.sp)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        bill.amount,
                        color = TextDark,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                    Text(statusText, color = statusColor, fontSize = 10.sp)
                }
            }
        }
    }
}

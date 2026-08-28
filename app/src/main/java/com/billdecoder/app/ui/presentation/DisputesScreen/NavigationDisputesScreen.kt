package com.billdecoder.app.ui.presentation.DisputesScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.billdecoder.app.ui.components.BottomBar
import com.billdecoder.app.ui.theme.Blue
import com.billdecoder.app.ui.theme.Cream
import com.billdecoder.app.ui.theme.Green
import com.billdecoder.app.ui.theme.Muted
import com.billdecoder.app.ui.theme.Orange
import com.billdecoder.app.ui.theme.TextDark

@Composable
fun DisputesScreen(
    onBack: () -> Unit,
    onOpenHome: () -> Unit,
    onOpenBills: () -> Unit,
    onOpenProfile: () -> Unit,
    viewModel: DisputesViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when (effect) {
                DisputesEffect.NavigateBack -> onBack()
                is DisputesEffect.NavigateToDispute -> Unit
            }
        }
    }

    LaunchedEffect(Unit) {
        viewModel.onIntent(DisputesIntent.ScreenStarted)
    }

    val active = state.disputes.firstOrNull { it.status != "Resolved" }
    val past = state.disputes.filter { it.status == "Resolved" }

    Scaffold(
        containerColor = Cream,
        bottomBar = {
            Surface(color = Color.White, shadowElevation = 2.dp) {
                BottomBar(
                    selected = "Disputes",
                    onHome = onOpenHome,
                    onBills = onOpenBills,
                    onDisputes = {},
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
                modifier = Modifier.padding(top = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { viewModel.onIntent(DisputesIntent.BackClicked) },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(Icons.Outlined.ArrowBack, contentDescription = "Back", tint = TextDark)
                }
                Text(
                    "Disputes",
                    color = TextDark,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 3.dp)
                )
            }

            Spacer(Modifier.height(9.dp))

            active?.let {
                ActiveDisputeCard(
                    dispute = it,
                    onClick = { viewModel.onIntent(DisputesIntent.DisputeClicked(it.id)) }
                )
            }

            Spacer(Modifier.height(14.dp))
            Text(
                "PAST DISPUTES",
                color = Muted,
                fontSize = 8.sp
            )
            Spacer(Modifier.height(6.dp))

            past.forEach { dispute ->
                PastDisputeCard(dispute) {
                    viewModel.onIntent(DisputesIntent.DisputeClicked(dispute.id))
                }
                Spacer(Modifier.height(7.dp))
            }
        }
    }
}

@Composable
private fun ActiveDisputeCard(
    dispute: DisputeUiModel,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3DF)),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(Modifier.fillMaxWidth()) {
            Box(
                Modifier
                    .width(3.dp)
                    .fillMaxHeight()
                    .background(Orange)
            )

            Column(Modifier.padding(horizontal = 13.dp, vertical = 12.dp)) {
                Text(
                    "D–2024–001",
                    color = TextDark,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Dr. James Wilson · CPT 99215",
                    color = Color(0xFF6E6E6E),
                    fontSize = 9.sp,
                    modifier = Modifier.padding(top = 5.dp)
                )
                Text(
                    "$285 disputed",
                    color = Orange,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 5.dp)
                )

                TimelineStep(
                    color = Green,
                    kind = TimelineKind.DONE,
                    title = "Dispute filed",
                    date = "Mar 16"
                )
                TimelineStep(
                    color = Orange,
                    kind = TimelineKind.LOADING,
                    title = "Under review by insurer",
                    date = "Mar 18"
                )
                TimelineStep(
                    color = Color(0xFFB9B9B9),
                    kind = TimelineKind.PENDING,
                    title = "Resolution",
                    date = "Pending"
                )

                Text(
                    "View dispute letter  ›",
                    color = Blue,
                    fontSize = 9.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

private enum class TimelineKind {
    DONE, LOADING, PENDING
}

@Composable
private fun TimelineStep(
    color: Color,
    kind: TimelineKind,
    title: String,
    date: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(43.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.width(25.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TimelineDot(color, kind)
        }

        Column {
            Text(
                title,
                color = if (kind == TimelineKind.PENDING) Muted else color,
                fontSize = 9.sp,
                fontWeight = if (kind == TimelineKind.LOADING) FontWeight.Medium else FontWeight.Normal
            )
            Text(
                date,
                color = Muted,
                fontSize = 7.sp,
                modifier = Modifier.padding(top = 1.dp)
            )
        }
    }
}

@Composable
private fun TimelineDot(color: Color, kind: TimelineKind) {
    Box(
        modifier = Modifier.size(18.dp),
        contentAlignment = Alignment.Center
    ) {
        when (kind) {
            TimelineKind.DONE -> {
                Surface(
                    modifier = Modifier.size(17.dp),
                    shape = CircleShape,
                    color = color
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("✓", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            TimelineKind.LOADING -> {
                Surface(
                    modifier = Modifier.size(18.dp),
                    shape = CircleShape,
                    color = color
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(11.dp),
                            color = Color.White,
                            strokeWidth = 1.7.dp
                        )
                    }
                }
            }
            TimelineKind.PENDING -> {
                Surface(
                    modifier = Modifier.size(16.dp),
                    shape = CircleShape,
                    color = Color.Transparent,
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFBDBDBD))
                ) {}
            }
        }
    }
}

@Composable
private fun PastDisputeCard(
    dispute: DisputeUiModel,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(11.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(63.dp)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier
                    .width(3.dp)
                    .height(45.dp)
                    .background(Green, RoundedCornerShape(2.dp))
            )
            Column(Modifier.padding(start = 10.dp).weight(1f)) {
                Text(
                    dispute.id,
                    color = TextDark,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    dispute.providerName,
                    color = Color(0xFF6D6D6D),
                    fontSize = 8.sp,
                    modifier = Modifier.padding(top = 3.dp)
                )
            }
            Text(
                dispute.amount,
                color = Green,
                fontSize = 8.sp,
                lineHeight = 11.sp
            )
        }
    }
}

package com.billdecoder.app.ui.presentation.ResultScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.billdecoder.app.ui.components.BottomBar
import com.billdecoder.app.ui.theme.*

@Composable
fun ResultScreen(
    billId: String,
    onBack: () -> Unit,
    onOpenHome: () -> Unit = {},
    onOpenBills: () -> Unit = {},
    onOpenDisputes: () -> Unit = {},
    onOpenProfile: () -> Unit = {}
) {
    Scaffold(bottomBar = {
        Surface(color = Color.White, shadowElevation = 2.dp) {
            BottomBar(
                "Home",
                onHome = onOpenHome,
                onBills = onOpenBills,
                onDisputes = onOpenDisputes,
                onProfile = onOpenProfile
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
                Modifier
                    .fillMaxWidth()
                    .background(Navy)
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Row {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Outlined.ArrowBack, null, tint = Color.White)
                    }
                    Text(
                        "Results",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f).padding(top = 11.dp)
                    )
                }
                Text("ANALYSIS COMPLETE", color = Color(0xFF98A9BE), fontSize = 9.sp)
                Text("Dr. James Wilson · NPI 1234567890", color = Color.White, fontSize = 10.sp)
                Text("Mar 15, 2025", color = Color(0xFF98A9BE), fontSize = 9.sp)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(top = 9.dp)
                ) {
                    Tag("3 charges", Blue); Tag("1 flag", Red); Tag("$285 overage", Red)
                }
                Row(modifier = Modifier.padding(top = 8.dp)) {
                    Text(
                        "⇩ Download PDF",
                        color = Color(0xFF9EAFC3),
                        fontSize = 9.sp,
                        modifier = Modifier.padding(end = 14.dp)
                    )
                    Text("⌯ Share", color = Color(0xFF9EAFC3), fontSize = 9.sp)
                }
            }
            Column(Modifier.padding(12.dp)) {
                Text("CHARGES REVIEWED", color = Muted, fontSize = 9.sp)
                Spacer(Modifier.height(8.dp))
                ChargeCard(
                    "⚠ Possible Upcoding", "99215", "Office visit, high complexity",
                    "$380", "$95", "+$285", Red
                )
                ChargeCard(
                    "✓ Verified Correct", "99213", "Office visit, low complexity",
                    "$95", "$95", "$0", Green
                )
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth().height(46.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Red)
                ) { Text("Dispute Flagged Charge", fontWeight = FontWeight.Bold) }
                TextButton(onClick = {}, modifier = Modifier.fillMaxWidth()) {
                    Text("Download Full Report", color = Blue)
                }
                Surface(
                    color = Color(0xFFE9F4DD),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "⌯  Share — I saved $285 today",
                        color = Green,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(12.dp)
                    )
                }
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun Tag(t: String, c: Color) {
    Surface(color = c, shape = RoundedCornerShape(12.dp)) {
        Text(t, color = Color.White, fontSize = 8.sp, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
    }
}

@Composable
private fun ChargeCard(title: String, code: String, desc: String, charged: String, expected: String, over: String, c: Color) {
    Card(
        colors = CardDefaults.cardColors(Color.White),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(title, color = c, fontSize = 9.sp, fontWeight = FontWeight.Bold)
            Text(code, color = c, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(desc, color = Muted, fontSize = 9.sp)
            Row(
                Modifier.fillMaxWidth().padding(top = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Metric("CHARGED", charged); Metric("EXPECTED", expected); Metric("OVERAGE", over)
            }
            Text(
                "Confidence                         87%",
                color = Muted,
                fontSize = 8.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
            LinearProgressIndicator(progress = { .87f }, modifier = Modifier.fillMaxWidth(), color = c)
        }
    }
}

@Composable
private fun Metric(a: String, b: String) = Column {
    Text(a, color = Muted, fontSize = 7.sp)
    Text(b, fontWeight = FontWeight.Bold, fontSize = 11.sp)
}

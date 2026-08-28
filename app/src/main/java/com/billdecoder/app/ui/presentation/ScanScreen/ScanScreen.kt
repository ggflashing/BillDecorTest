package com.billdecoder.app.ui.presentation.ScanScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.UploadFile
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
import com.billdecoder.app.ui.theme.*

@Composable
fun ScanScreen(
    onBack: () -> Unit,
    onBillAnalyzed: (String) -> Unit,
    viewModel: ScanViewModel = hiltViewModel()
) {
    LaunchedEffect(viewModel) {
        viewModel.effect.collect { effect ->
            when (effect) {
                ScanEffect.NavigateBack -> onBack()
                is ScanEffect.NavigateToResult -> onBillAnalyzed(effect.billId)
            }
        }
    }

    Column(Modifier
        .fillMaxSize()
        .background(Cream)
        .padding(horizontal = 20.dp, vertical = 24.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { viewModel.onIntent(ScanIntent.BackClicked) }) {
                Icon(
                    Icons.Outlined.ArrowBack,
                    null
                )
            }
            Text(
                "Scan Bill",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                modifier = Modifier.weight(1f),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            Spacer(Modifier.width(48.dp))
        }
        Spacer(Modifier.height(20.dp))
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(144.dp)
                .border(1.dp, Color(0xFFD6D6D6), RoundedCornerShape(18.dp)),
            colors = CardDefaults.cardColors(Cream),
            shape = RoundedCornerShape(18.dp),
            onClick = { viewModel.onIntent(ScanIntent.BillCaptured("demo-bill")) }
        ) {
            Column(
                Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    Icons.Outlined.UploadFile,
                    null,
                    tint = Color(0xFF98A4B7),
                    modifier = Modifier.size(42.dp)
                )
                Text("Drop your bill here", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Text(
                    "Supports PDF, JPG, PNG, EOB",
                    color = Muted,
                    fontSize = 9.sp,
                    modifier = Modifier.padding(top = 7.dp)
                )
            }
        }
        Spacer(Modifier.height(18.dp))
        Text(
            "────────────  or  ────────────",
            color = Muted,
            fontSize = 9.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(Modifier.height(12.dp))
        OutlinedButton(
            onClick = { viewModel.onIntent(ScanIntent.BillCaptured("gallery-demo")) },
            modifier = Modifier
                .fillMaxWidth()
                .height(40.dp),
            shape = RoundedCornerShape(10.dp)
        ) {
            Icon(Icons.Outlined.Image, null, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(8.dp))
            Text("Choose from gallery", fontSize = 12.sp)
        }
        TextButton(
            onClick = { viewModel.onIntent(ScanIntent.BillCaptured("manual-demo")) },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) { Text("T  Enter codes manually", color = Blue, fontSize = 12.sp) }
    }
}

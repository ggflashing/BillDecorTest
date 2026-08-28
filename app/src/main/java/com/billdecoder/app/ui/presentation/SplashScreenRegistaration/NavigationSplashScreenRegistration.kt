package com.billdecoder.app.ui.presentation.SplashScreenRegistaration

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.billdecoder.app.ui.theme.Navy

@Composable
fun WelcomeScreen(onContinue: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Navy)
            .padding(horizontal = 28.dp, vertical = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .background(Color(0xFF2E66D0), RoundedCornerShape(16.dp))
                .padding(14.dp)
        ) { Icon(Icons.Default.Add, null, tint = Color.White, modifier = Modifier.height(32.dp)) }
        Spacer(Modifier.height(16.dp))
        Text("BillDecoder", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text(
            "Your advocate for every medical\nbill.",
            color = Color(0xFF8D9BB0),
            fontSize = 13.sp,
            lineHeight = 19.sp
        )
        Spacer(Modifier.height(72.dp))
        listOf(
            "   Continue with Apple",
            "G   Continue with Google",
            "𝕏   Continue with X"
        ).forEachIndexed { index, label ->
            Button(
                onClick = onContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .padding(vertical = 4.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (index == 2) Color(
                        0xFF1A1A1A
                    ) else Color.White, contentColor = if (index == 2) Color.White else Color.Black
                )
            ) { Text(label, fontSize = 13.sp) }
        }
        Spacer(Modifier.height(18.dp))
        Text("────────  or  ────────", color = Color(0xFF4C5A70), fontSize = 11.sp)
        Spacer(Modifier.height(14.dp))
        Text("Continue without account →", color = Color(0xFF6F7D92), fontSize = 12.sp)
        Spacer(Modifier.height(70.dp))
        Text(
            "By continuing you agree to our Terms & Privacy Policy",
            color = Color(0xFF536176),
            fontSize = 8.sp
        )
    }
}

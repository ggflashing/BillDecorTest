package com.billdecoder.app.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.billdecoder.app.ui.theme.Blue
import com.billdecoder.app.ui.theme.Muted

@Composable
fun BottomBar(
    selected: String,
    onHome: () -> Unit,
    onBills: () -> Unit,
    onDisputes: () -> Unit,
    onProfile: () -> Unit
) {
    val items = listOf(
        Triple("Home", Icons.Outlined.Home, onHome),
        Triple("My Bills", Icons.Outlined.Description, onBills),
        Triple("Disputes", Icons.Outlined.ChatBubbleOutline, onDisputes),
        Triple("Profile", Icons.Outlined.PersonOutline, onProfile)
    )

    // Outer box grows to include the system navigation-bar inset, so the white
    // background extends behind the gesture/nav buttons while the actual
    // icons+labels stay above them (inside the fixed 72dp content row).
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { (label, icon, action) ->
                val active = selected == label
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(onClick = action)
                        .padding(top = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = if (active) Blue else Muted,
                        modifier = Modifier.height(26.dp)
                    )
                    Text(
                        text = label,
                        color = if (active) Blue else Muted,
                        fontSize = 10.sp,
                        lineHeight = 12.sp
                    )
                }
            }
        }
    }
}

package com.drdisagree.teledrive.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.drdisagree.teledrive.domain.model.DriveChannel

@Composable
fun DriveAvatarSwitcher(
    channel: DriveChannel,
    canCycle: Boolean,
    onCycle: (Int) -> Unit,
    size: Dp = 48.dp,
    contentDescription: String? = null
) {
    val shape = RoundedCornerShape(4.dp)
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(size)
            .background(Color(0xFFFFE600), shape)
            .border(2.dp, MaterialTheme.colorScheme.outline, shape)
    ) {
        Text(
            text = "S",
            color = Color(0xFF0A0A0A),
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Black,
            fontSize = (size.value * 0.56f).sp
        )
    }
}
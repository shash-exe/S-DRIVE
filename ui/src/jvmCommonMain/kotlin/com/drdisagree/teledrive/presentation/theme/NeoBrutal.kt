package com.drdisagree.teledrive.presentation.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class NeoBrutalStyle(
    val border: BorderStroke,
    val shadowColor: Color,
    val shadowOffset: Dp = 5.dp,
    val cornerRadius: Dp = 4.dp,
    val isGlass: Boolean = false
)

val LocalNeoBrutalStyle = compositionLocalOf<NeoBrutalStyle?> { null }
val LocalNeoBrutalBorder = compositionLocalOf<BorderStroke?> { null }
val LocalIsNeoBrutal = compositionLocalOf { false }

/**
 * Draws a true Neo-Brutalist flat offset shadow (no blur, no spread) plus a hard border.
 */
@Composable
fun Modifier.neoBrutalBox(
    style: NeoBrutalStyle? = LocalNeoBrutalStyle.current,
    shape: Shape = RoundedCornerShape(style?.cornerRadius ?: 4.dp),
    shadowOffset: Dp = style?.shadowOffset ?: 5.dp
): Modifier {
    if (style == null) return this
    val withShadow = if (!style.isGlass && shadowOffset > 0.dp) {
        this.drawBehind {
            val offsetPx = shadowOffset.toPx()
            val radiusPx = style.cornerRadius.toPx()
            drawRoundRect(
                color = style.shadowColor,
                topLeft = Offset(offsetPx, offsetPx),
                size = size,
                cornerRadius = CornerRadius(radiusPx, radiusPx)
            )
        }
    } else {
        this
    }
    return withShadow.border(style.border, shape)
}
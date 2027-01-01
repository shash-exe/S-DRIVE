package com.drdisagree.teledrive.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.drdisagree.teledrive.presentation.theme.LocalIsNeoBrutal
import com.drdisagree.teledrive.presentation.theme.neoBrutalBox

@Composable
fun GroupedList(
    modifier: Modifier = Modifier,
    horizontalPadding: Dp = 16.dp,
    content: GroupedListScope.() -> Unit
) {
    val items = GroupedListScope().apply(content).items
    if (items.isEmpty()) return

    val isNeoBrutal = LocalIsNeoBrutal.current
    val visibleIndices = items.mapIndexedNotNull { index, item ->
        index.takeIf { item.visible }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = horizontalPadding)
    ) {
        items.forEachIndexed { index, item ->
            val position = visibleIndices.indexOf(index)
            val shape by animateShapeCorners(
                isFirst = position == 0,
                isLast = position >= 0 && position == visibleIndices.lastIndex,
                isNeoBrutal = isNeoBrutal
            )

            AnimatedVisibility(
                visible = item.visible,
                enter = expandVertically(spring(stiffness = Spring.StiffnessMediumLow)) +
                        fadeIn(spring(stiffness = Spring.StiffnessMediumLow)),
                exit = shrinkVertically(spring(stiffness = Spring.StiffnessMediumLow)) +
                        fadeOut()
            ) {
                Column {
                    Surface(
                        shape = shape,
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier
                            .fillMaxWidth()
                            .then(if (isNeoBrutal) Modifier.neoBrutalBox(shape = shape, shadowOffset = 4.dp) else Modifier)
                    ) {
                        item.content()
                    }
                    Spacer(Modifier.height(if (isNeoBrutal) 8.dp else 2.dp))
                }
            }
        }
    }
}

@Composable
private fun animateShapeCorners(isFirst: Boolean, isLast: Boolean, isNeoBrutal: Boolean): State<Shape> {
    val outer = if (isNeoBrutal) 4.dp else OUTER_CORNER
    val inner = if (isNeoBrutal) 4.dp else INNER_CORNER
    val top by animateDpAsState(
        targetValue = if (isFirst) outer else inner,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "topCorner"
    )
    val bottom by animateDpAsState(
        targetValue = if (isLast) outer else inner,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "bottomCorner"
    )

    return remember(isNeoBrutal) {
        derivedStateOf {
            RoundedCornerShape(
                topStart = top,
                topEnd = top,
                bottomStart = bottom,
                bottomEnd = bottom
            )
        }
    }
}

private val OUTER_CORNER = 24.dp
private val INNER_CORNER = 6.dp
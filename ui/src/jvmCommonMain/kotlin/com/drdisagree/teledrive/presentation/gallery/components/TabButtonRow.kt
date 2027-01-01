package com.drdisagree.teledrive.presentation.gallery.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.drdisagree.teledrive.presentation.components.glass.GlassBackdrop
import com.drdisagree.teledrive.presentation.gallery.GalleryTab
import com.drdisagree.teledrive.presentation.theme.LocalIsNeoBrutal
import com.drdisagree.teledrive.presentation.theme.neoBrutalBox
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun TabButtonRow(
    selected: GalleryTab,
    onSelect: (GalleryTab) -> Unit,
    backdrop: GlassBackdrop?,
    compact: Boolean
) {
    val isNeoBrutal = LocalIsNeoBrutal.current
    val shape = RoundedCornerShape(4.dp)

    Row(
        modifier = if (compact) Modifier else Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        GalleryTab.entries.forEach { tab ->
            val checked = tab == selected
            val interactionSource = remember { MutableInteractionSource() }
            val hovered by interactionSource.collectIsHoveredAsState()

            val bg = when {
                checked -> MaterialTheme.colorScheme.primary
                hovered -> MaterialTheme.colorScheme.surfaceContainerHigh
                else -> MaterialTheme.colorScheme.surfaceContainer
            }
            val fg = if (checked) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface

            Box(
                contentAlignment = Alignment.Center,
                modifier = (if (compact) Modifier else Modifier.weight(1f))
                    .then(
                        if (isNeoBrutal && checked) {
                            Modifier.neoBrutalBox(shape = shape, shadowOffset = 2.dp)
                        } else if (isNeoBrutal && hovered) {
                            Modifier.border(2.dp, MaterialTheme.colorScheme.outline, shape)
                        } else {
                            Modifier
                        }
                    )
                    .clip(shape)
                    .background(bg, shape)
                    .clickable(
                        interactionSource = interactionSource,
                        indication = null
                    ) { onSelect(tab) }
                    .padding(
                        horizontal = if (compact) COMPACT_TAB_PADDING else 8.dp,
                        vertical = 10.dp
                    )
            ) {
                Text(
                    text = if (isNeoBrutal) stringResource(tab.labelRes).uppercase() else stringResource(tab.labelRes),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (checked) FontWeight.Bold else FontWeight.Medium,
                    color = fg,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

private val COMPACT_TAB_PADDING = 20.dp
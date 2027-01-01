package com.drdisagree.teledrive.presentation.onboarding.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.drdisagree.teledrive.presentation.theme.LocalNeoBrutalBorder
import com.drdisagree.teledrive.presentation.theme.neoBrutalBox

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun BigButton(
    label: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
    loading: Boolean = false
) {
    val shape = RoundedCornerShape(4.dp)
    Button(
        onClick = onClick,
        shape = shape,
        border = LocalNeoBrutalBorder.current,
        enabled = enabled,
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .then(if (enabled) Modifier.neoBrutalBox(shape = shape, shadowOffset = 4.dp) else Modifier)
    ) {
        if (loading) {
            LoadingIndicator(
                color = LocalContentColor.current,
                modifier = Modifier.size(24.dp)
            )
            Spacer(Modifier.size(10.dp))
        }
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
    }
}
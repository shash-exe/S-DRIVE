package com.drdisagree.teledrive.presentation.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.drdisagree.teledrive.domain.model.ThemeColor
import com.drdisagree.teledrive.domain.model.ThemeStyle
import com.materialkolor.rememberDynamicColorScheme

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun TeleDriveTheme(
    darkTheme: Boolean = systemDarkTheme(),
    themeColor: ThemeColor? = null,
    themeStyle: ThemeStyle = ThemeStyle.NEO_BRUTALISM_LIGHT,
    pureBlack: Boolean = false,
    content: @Composable () -> Unit
) {
    val isForcedLight = themeStyle == ThemeStyle.NEO_BRUTALISM_LIGHT
    val isForcedDark = themeStyle == ThemeStyle.NEO_BRUTALISM_AMOLED_DARK ||
        themeStyle == ThemeStyle.NEO_BRUTALISM_AMOLED_LIQUID_GLASS
    val effectiveDark = when {
        isForcedLight -> false
        isForcedDark -> true
        else -> darkTheme
    }

    val useSystem = themeColor == null || themeColor == ThemeColor.AUTO
    val baseScheme = (if (useSystem) platformColorScheme(effectiveDark) else null)
        ?: rememberDynamicColorScheme(
            seedColor = (themeColor ?: ThemeColor.BLUE).seedColor,
            isDark = effectiveDark,
            style = com.materialkolor.PaletteStyle.TonalSpot
        )

    val colorScheme = when (themeStyle) {
        ThemeStyle.NEO_BRUTALISM_LIGHT -> baseScheme.copy(
            primary = Color(0xFFFFE600),
            onPrimary = Color(0xFF0A0A0A),
            primaryContainer = Color(0xFFFFE600),
            onPrimaryContainer = Color(0xFF0A0A0A),
            secondary = Color(0xFF00C2CB),
            onSecondary = Color(0xFF0A0A0A),
            tertiary = Color(0xFFFF3EA5),
            onTertiary = Color(0xFF0A0A0A),
            background = Color(0xFFFFFEF0),
            surface = Color(0xFFFFFEF0),
            surfaceContainer = Color(0xFFFFFFFF),
            surfaceContainerHigh = Color(0xFFFFFFFF),
            onBackground = Color(0xFF0A0A0A),
            onSurface = Color(0xFF0A0A0A),
            onSurfaceVariant = Color(0xFF333333),
            outline = Color(0xFF0A0A0A),
            outlineVariant = Color(0xFF0A0A0A)
        )
        ThemeStyle.NEO_BRUTALISM_AMOLED_DARK -> baseScheme.copy(
            background = Color(0xFF09090B),
            onBackground = Color(0xFFFAFAFA),
            surface = Color(0xFF121215),
            onSurface = Color(0xFFFAFAFA),
            surfaceVariant = Color(0xFF1A1A1E),
            onSurfaceVariant = Color(0xFFA1A1AA),
            surfaceContainerLowest = Color(0xFF09090B),
            surfaceContainerLow = Color(0xFF101013),
            surfaceContainer = Color(0xFF121215),
            surfaceContainerHigh = Color(0xFF18181B),
            surfaceContainerHighest = Color(0xFF202024),
            primary = Color(0xFFFAFAFA),
            onPrimary = Color(0xFF09090B),
            secondary = Color(0xFFA1A1AA),
            onSecondary = Color(0xFF09090B),
            outline = Color(0xFF27272A),
            outlineVariant = Color(0xFF27272A),
            error = Color(0xFFEF4444),
            onError = Color(0xFFFAFAFA)
        ).copy(
            primary = Color(0xFFFFE600),
            onPrimary = Color(0xFF0A0A0A),
            primaryContainer = Color(0xFFFFE600),
            onPrimaryContainer = Color(0xFF0A0A0A),
            secondary = Color(0xFF00C2CB),
            onSecondary = Color(0xFF0A0A0A),
            tertiary = Color(0xFFFF3EA5),
            onTertiary = Color(0xFFFFFFFF),
            background = Color(0xFF000000),
            surface = Color(0xFF000000),
            surfaceContainer = Color(0xFF0D0D0D),
            surfaceContainerHigh = Color(0xFF161616),
            onBackground = Color(0xFFF5F5F5),
            onSurface = Color(0xFFF5F5F5),
            onSurfaceVariant = Color(0xFFBDBDBD),
            outline = Color(0xFFFFFFFF),
            outlineVariant = Color(0xFF333333)
        )
        ThemeStyle.NEO_BRUTALISM_AMOLED_LIQUID_GLASS -> baseScheme.toPureBlack().copy(
            primary = Color(0xFF00C2CB),
            onPrimary = Color(0xFF0A0A0A),
            primaryContainer = Color(0x9900C2CB),
            onPrimaryContainer = Color(0xFFFFFFFF),
            secondary = Color(0xFFC4A1FF),
            onSecondary = Color(0xFF0A0A0A),
            background = Color(0xFF000000),
            surface = Color(0x990A0A0A),
            surfaceContainer = Color(0xB30D0D0D),
            surfaceContainerHigh = Color(0xCC1A1A1A),
            onBackground = Color(0xFFF5F5F5),
            onSurface = Color(0xFFF5F5F5),
            onSurfaceVariant = Color(0xCCFFFFFF),
            outline = Color(0x66FFFFFF),
            outlineVariant = Color(0x33FFFFFF)
        )
        else -> if (effectiveDark && pureBlack) baseScheme.toPureBlack() else baseScheme
    }

    val neoBrutalStyle = when (themeStyle) {
        ThemeStyle.NEO_BRUTALISM_LIGHT -> NeoBrutalStyle(
            border = BorderStroke(2.dp, Color(0xFF0A0A0A)),
            shadowColor = Color(0xFF0A0A0A),
            shadowOffset = 3.dp,
            cornerRadius = 4.dp,
            isGlass = false
        )
        ThemeStyle.NEO_BRUTALISM_AMOLED_DARK -> NeoBrutalStyle(
            border = BorderStroke(2.dp, Color(0xFFFFFFFF)),
            shadowColor = Color(0xFFFFE600),
            shadowOffset = 3.dp,
            cornerRadius = 4.dp,
            isGlass = false
        )
        ThemeStyle.NEO_BRUTALISM_AMOLED_LIQUID_GLASS -> NeoBrutalStyle(
            border = BorderStroke(1.5.dp, Color(0x66FFFFFF)),
            shadowColor = Color.Transparent,
            shadowOffset = 0.dp,
            cornerRadius = 4.dp,
            isGlass = true
        )
        else -> null
    }

    val shapes = if (neoBrutalStyle != null) NeoBrutalistShapes else TeleDriveShapes

    PlatformThemeSideEffects(darkTheme = effectiveDark)

    CompositionLocalProvider(
        LocalNeoBrutalStyle provides neoBrutalStyle,
        LocalNeoBrutalBorder provides neoBrutalStyle?.border,
        LocalIsNeoBrutal provides (neoBrutalStyle != null)
    ) {
        MaterialExpressiveTheme(
            colorScheme = colorScheme,
            motionScheme = MotionScheme.expressive(),
            typography = TeleDriveTypography,
            shapes = shapes,
            content = content
        )
    }
}
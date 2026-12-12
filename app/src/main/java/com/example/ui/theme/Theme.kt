package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val StorybookDayColors = lightColorScheme(
    primary = ForestMoss,
    onPrimary = Color.White,
    primaryContainer = MeadowMist,
    onPrimaryContainer = DeepForest,
    secondary = GoldenKeyAmber,
    onSecondary = Color.White,
    secondaryContainer = GoldenHighlight,
    onSecondaryContainer = Color(0xFF4D3100),
    tertiary = CarrotCoral,
    onTertiary = Color.White,
    tertiaryContainer = CarrotSoft,
    onTertiaryContainer = Color(0xFF5A1F0E),
    background = CreamParchment,
    onBackground = WoodlandInk,
    surface = SoftWarmPaper,
    onSurface = WoodlandInk,
    surfaceVariant = MeadowMist,
    onSurfaceVariant = MutedSageInk,
    outline = WarmOutline
)

private val StorybookNightColors = darkColorScheme(
    primary = SoftMintPrimary,
    onPrimary = DeepForest,
    primaryContainer = NightCardElevated,
    onPrimaryContainer = SoftMintPrimary,
    secondary = MoonlightGold,
    onSecondary = Color(0xFF3A2800),
    secondaryContainer = Color(0xFF3E3012),
    onSecondaryContainer = MoonlightGold,
    tertiary = NightCoral,
    onTertiary = Color(0xFF46160B),
    tertiaryContainer = Color(0xFF42221B),
    onTertiaryContainer = NightCoral,
    background = StarryForestBg,
    onBackground = WarmMoonText,
    surface = NightBarkSurface,
    onSurface = WarmMoonText,
    surfaceVariant = NightCardElevated,
    onSurfaceVariant = MutedMoonText,
    outline = NightOutline
)

private val StorybookShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun FalfulStoryTheme(
    nightMode: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (nightMode) StorybookNightColors else StorybookDayColors

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = StorybookTypography,
            shapes = StorybookShapes,
            content = content
        )
    }
}

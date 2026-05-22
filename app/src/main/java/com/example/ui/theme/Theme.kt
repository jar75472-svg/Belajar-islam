package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = SageGreen,
    onPrimary = DarkBackground,
    primaryContainer = ForestGreen,
    onPrimaryContainer = DarkOnBackground,
    secondary = MossGreen,
    onSecondary = DarkBackground,
    secondaryContainer = DarkSurfaceContainer,
    onSecondaryContainer = DarkOnSurface,
    tertiary = SageGreenLight,
    onTertiary = DarkBackground,
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceContainer,
    onSurfaceVariant = DarkOnSurface
)

private val LightColorScheme = lightColorScheme(
    primary = ForestGreen,
    onPrimary = CreamWarmBg,
    primaryContainer = MossGreen,
    onPrimaryContainer = CreamWarmBg,
    secondary = SageGreen,
    onSecondary = EarthyDark,
    secondaryContainer = CreamWarmSurface,
    onSecondaryContainer = EarthyDark,
    tertiary = MossGreen,
    onTertiary = CreamWarmBg,
    background = CreamWarmBg,
    onBackground = EarthyDark,
    surface = Color.White,
    onSurface = EarthyDark,
    surfaceVariant = CreamWarmSurface,
    onSurfaceVariant = EarthyDark
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Set false to prioritize our handcrafted premium color branding
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

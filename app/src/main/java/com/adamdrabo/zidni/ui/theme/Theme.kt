package com.adamdrabo.zidni.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class ZidniColors(
    val success: Color,
    val tabBar: Color,
    val tabBarBorder: Color,
    val tabBarContent: Color,
)

private val LightZidniColors = ZidniColors(
    success = LightSuccess,
    tabBar = LightText,
    tabBarBorder = Color.Transparent,
    tabBarContent = DarkTextSecondary,
)

private val DarkZidniColors = ZidniColors(
    success = DarkSuccess,
    tabBar = DarkCard,
    tabBarBorder = DarkBorder,
    tabBarContent = DarkTextSecondary,
)

private val LocalZidniColors = staticCompositionLocalOf { LightZidniColors }

private val LightColorScheme = lightColorScheme(
    primary = LightText,
    onPrimary = LightBackground,
    primaryContainer = LightText,
    onPrimaryContainer = LightBackground,
    secondary = Accent,
    onSecondary = OnAccent,
    secondaryContainer = Accent,
    onSecondaryContainer = OnAccent,
    tertiary = Accent,
    onTertiary = OnAccent,
    background = LightBackground,
    onBackground = LightText,
    surface = LightBackground,
    onSurface = LightText,
    surfaceVariant = LightBorder,
    onSurfaceVariant = LightTextSecondary,
    surfaceContainerLowest = LightCard,
    surfaceContainerLow = LightCard,
    surfaceContainer = LightCard,
    surfaceContainerHigh = LightCard,
    surfaceContainerHighest = LightCard,
    outline = LightBorder,
    outlineVariant = LightBorder,
    error = LightError,
    onError = LightCard,
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkText,
    onPrimary = DarkBackground,
    primaryContainer = DarkText,
    onPrimaryContainer = DarkBackground,
    secondary = Accent,
    onSecondary = OnAccent,
    secondaryContainer = Accent,
    onSecondaryContainer = OnAccent,
    tertiary = Accent,
    onTertiary = OnAccent,
    background = DarkBackground,
    onBackground = DarkText,
    surface = DarkBackground,
    onSurface = DarkText,
    surfaceVariant = DarkBorder,
    onSurfaceVariant = DarkTextSecondary,
    surfaceContainerLowest = DarkCard,
    surfaceContainerLow = DarkCard,
    surfaceContainer = DarkCard,
    surfaceContainerHigh = DarkCard,
    surfaceContainerHighest = DarkCard,
    outline = DarkBorder,
    outlineVariant = DarkBorder,
    error = DarkError,
    onError = DarkBackground,
)

@Composable
fun ZidniTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val zidniColors = if (darkTheme) DarkZidniColors else LightZidniColors

    CompositionLocalProvider(LocalZidniColors provides zidniColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = Shapes,
            content = content,
        )
    }
}

object ZidniTheme {
    val colors: ZidniColors
        @Composable
        @ReadOnlyComposable
        get() = LocalZidniColors.current
}
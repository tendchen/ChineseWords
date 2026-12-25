package com.tendchen.chinesewords.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = JadePrimaryDark,
    onPrimary = JadeOnPrimaryDark,
    primaryContainer = JadeContainerDark,
    onPrimaryContainer = JadeOnContainerDark,
    secondary = AmberSecondaryDark,
    onSecondary = AmberOnSecondaryDark,
    secondaryContainer = AmberContainerDark,
    onSecondaryContainer = AmberOnContainerDark,
    tertiary = PlumTertiaryDark,
    onTertiary = PlumOnTertiaryDark,
    tertiaryContainer = PlumContainerDark,
    onTertiaryContainer = PlumOnContainerDark,
    background = NightBackground,
    onBackground = NightOnSurface,
    surface = NightSurface,
    onSurface = NightOnSurface,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = NightOnSurfaceVariant
)

private val LightColorScheme = lightColorScheme(
    primary = JadePrimary,
    onPrimary = JadeOnPrimary,
    primaryContainer = JadeContainer,
    onPrimaryContainer = JadeOnContainer,
    secondary = AmberSecondary,
    onSecondary = AmberOnSecondary,
    secondaryContainer = AmberContainer,
    onSecondaryContainer = AmberOnContainer,
    tertiary = PlumTertiary,
    onTertiary = PlumOnTertiary,
    tertiaryContainer = PlumContainer,
    onTertiaryContainer = PlumOnContainer,
    background = CreamBackground,
    onBackground = InkOnBackground,
    surface = SurfaceWhite,
    onSurface = InkOnBackground,
    surfaceVariant = SandSurfaceVariant,
    onSurfaceVariant = MutedOnSurfaceVariant,
    outline = SoftOutline
)

@Composable
fun ChineseWordsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

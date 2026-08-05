package com.civdevops.cyptoinfo.presentation.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorPalette = darkColorScheme(
    primary = LightPurple,
    background = DarkPurple,
    onBackground = TextWhite,
    onPrimary = DarkPurple,
    secondary = TextWhite
)

private val LightColorPalette = lightColorScheme(
    primary = ColorPrimary,
    background = LightPurple,
    onBackground = MediumPurple,
    onPrimary = DarkPurple,
    secondary = MediumPurple
)

@Composable
fun CryptoAppTheme(darkTheme: Boolean = true, content: @Composable () -> Unit) {
    val colors = if (darkTheme) {
        DarkColorPalette
    } else {
        LightColorPalette
    }

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}
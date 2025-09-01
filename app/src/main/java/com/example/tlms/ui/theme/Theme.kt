package com.example.tlms.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Yellow = Color(0xFFFFD633)
private val Black = Color(0xFF000000)
private val White = Color(0xFFFFFFFF)

private val LightColors = lightColorScheme(
    primary = Yellow,
    onPrimary = Black,
    primaryContainer = Yellow,
    onPrimaryContainer = Black,
    secondary = Black,
    onSecondary = White,
    background = White,
    onBackground = Black,
    surface = White,
    onSurface = Black,
    error = Color(0xFFB00020)
)

private val DarkColors = darkColorScheme(
    primary = Yellow,
    onPrimary = Black,
    primaryContainer = Yellow,
    onPrimaryContainer = Black,
    secondary = Yellow,
    onSecondary = Black,
    background = Black,
    onBackground = White,
    surface = Black,
    onSurface = White,
    error = Color(0xFFCF6679)
)

@Composable
fun TLMSTheme(content: @Composable () -> Unit) {
    val colors = if (isSystemInDarkTheme()) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}


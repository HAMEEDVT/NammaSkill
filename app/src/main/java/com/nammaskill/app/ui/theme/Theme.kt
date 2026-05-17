package com.nammaskill.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = DeepBlue,
    secondary = SoftOrange,
    tertiary = SuccessGreen,
    background = androidx.compose.ui.graphics.Color.White,
    surface = androidx.compose.ui.graphics.Color.White,
    onPrimary = androidx.compose.ui.graphics.Color.White,
    onBackground = androidx.compose.ui.graphics.Color.Black,
    onSurface = androidx.compose.ui.graphics.Color.Black
)

private val DarkColors = darkColorScheme(
    primary = DeepBlue,
    secondary = SoftOrange,
    tertiary = SuccessGreen,
    background = androidx.compose.ui.graphics.Color.Black,
    surface = androidx.compose.ui.graphics.Color.DarkGray,
)

@Composable
fun NammaSkillTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    // Force light theme (white) even if system is in dark mode
    val colors = LightColors

    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}

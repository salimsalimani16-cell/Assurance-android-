package com.assurauto.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val VertAssurance = Color(0xFF1B5E20)
private val VertClair = Color(0xFF4CAF50)

private val LightColors = lightColorScheme(
    primary = VertAssurance,
    secondary = VertClair
)

private val DarkColors = darkColorScheme(
    primary = VertClair,
    secondary = VertAssurance
)

@Composable
fun AssurAutoTheme(content: @Composable () -> Unit) {
    val colors = if (isSystemInDarkTheme()) DarkColors else LightColors
    MaterialTheme(colorScheme = colors, content = content)
}

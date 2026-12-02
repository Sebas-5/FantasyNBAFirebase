package com.example.fantasynba.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = AzulClaro,
    secondary = RojoClaro,
    tertiary = Naranja
)

private val LightColorScheme = lightColorScheme(
    primary = AzulNBA,
    secondary = RojoNBA,
    tertiary = Naranja
)

@Composable
fun FantasyNBATheme(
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

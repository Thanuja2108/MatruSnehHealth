package com.mindmatrix.matrusneh.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = SeedGreen,
    secondary = LeafGreen,
    tertiary = MilletYellow,
    error = AlertRed,
    background = WarmCream,
)

private val DarkColors = darkColorScheme(
    primary = MilletYellow,
    secondary = SeedGreen,
    tertiary = LeafGreen,
    error = AlertRed,
)

@Composable
fun MatruSnehTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content,
    )
}

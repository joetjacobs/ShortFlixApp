package com.shortflix.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val ShortFlixColors = darkColorScheme(
    primary = RedPrimary,
    secondary = TextMuted,
    background = BlackBase,
    surface = SurfaceDark
)

@Composable
fun ShortFlixTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ShortFlixColors,
        typography = Typography,
        content = content
    )
}


package com.example.skychat.ui.theme.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val SkyCastColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80,
    background = DarkBlue,
    surface = DarkBlue
)

@Composable
fun SkyCastTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SkyCastColorScheme,
        typography = Typography,
        content = content
    )
}

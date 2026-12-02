package com.masape.popmatch.ui.theme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color



private val PopMatchSteelScheme = darkColorScheme(
    primary = CinemaAmber,
    onPrimary = Color(0xFF0F171E),
    secondary = PopGold,
    onSecondary = Color(0xFF0F171E),
    tertiary = IceTeal,
    onTertiary = Color(0xFF0F171E),
    background = MidnightSteel,
    onBackground = FrostWhite,
    surface = SteelSurface,
    onSurface = FrostWhite,
    surfaceVariant = SteelSlate,
    onSurfaceVariant = MistGray

)

@Composable
fun PopMatchTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = PopMatchSteelScheme,
        typography = Typography,
        content = content
    )
}
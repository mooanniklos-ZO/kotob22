package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = ForestGreen80,
    secondary = LeafGreen80,
    tertiary = HarvestGold80,
    background = DarkBackground,
    surface = DarkSurface,
    onPrimary = Color(0xFF003300),
    onSecondary = Color(0xFF003300),
    onTertiary = Color(0xFF332000),
    onBackground = Color(0xFFE2EBE2),
    onSurface = Color(0xFFE2EBE2),
    surfaceVariant = Color(0xFF263327),
    onSurfaceVariant = Color(0xFFC2D2C3)
)

private val LightColorScheme = lightColorScheme(
    primary = ForestGreen40,
    secondary = LeafGreen40,
    tertiary = HarvestGold40,
    background = EarthWarmBg,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF191C19),
    onSurface = Color(0xFF191C19),
    surfaceVariant = SurfaceContainerLight,
    onSurfaceVariant = Color(0xFF414941),
    outline = CardBorderLight
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

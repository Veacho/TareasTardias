package com.example.logronocityguide.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = RiojaRed,
    secondary = VineyardGreen,
    tertiary = VineyardGreen,
    background = Cream,
    surface = White,
    surfaceContainerLowest = Cream,
    primaryContainer = Stone,
    secondaryContainer = androidx.compose.ui.graphics.Color(0xFFDDEBDD),
)

private val DarkColors = darkColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFFFFB4A9),
    secondary = androidx.compose.ui.graphics.Color(0xFFA8D5AE),
    tertiary = androidx.compose.ui.graphics.Color(0xFFA8D5AE),
)

@Composable
fun LogronoCityGuideTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}

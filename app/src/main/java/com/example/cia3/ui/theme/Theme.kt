package com.example.cia3.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = TeslaRed,
    secondary = CybertruckGrey,
    tertiary = MarsOrange,
    background = DeepSpaceBlack,
    surface = DarkGrey,
    onPrimary = MinimalWhite,
    onSecondary = DeepSpaceBlack,
    onTertiary = DeepSpaceBlack,
    onBackground = MinimalWhite,
    onSurface = MinimalWhite,
)

private val LightColorScheme = lightColorScheme(
    primary = DeepSpaceBlack,
    secondary = TeslaRed,
    tertiary = StarshipGold,
    background = MinimalWhite,
    surface = MinimalWhite,
    onPrimary = MinimalWhite,
    onSecondary = MinimalWhite,
    onTertiary = DeepSpaceBlack,
    onBackground = DeepSpaceBlack,
    onSurface = DeepSpaceBlack,
)

@Composable
fun CIA3Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Disabled for Elon/X aesthetic consistency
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
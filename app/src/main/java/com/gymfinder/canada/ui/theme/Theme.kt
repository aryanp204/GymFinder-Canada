package com.gymfinder.canada.ui.theme

import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.gymfinder.canada.domain.model.ThemeMode

private val GymFinderDarkColorScheme = darkColorScheme(
    primary = PrimaryOrange,
    onPrimary = Color.White,
    primaryContainer = DarkOrangeAccent,
    onPrimaryContainer = SecondaryOrange,
    secondary = SecondaryOrange,
    onSecondary = Color.Black,
    background = MainBackgroundDark,
    onBackground = PrimaryTextDark,
    surface = SecondaryBackgroundDark,
    onSurface = PrimaryTextDark,
    surfaceVariant = CardBackgroundDark,
    onSurfaceVariant = SecondaryTextDark,
    outline = CardBorderDark
)

private val GymFinderLightColorScheme = lightColorScheme(
    primary = PrimaryOrangeLight,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFE8DF),
    onPrimaryContainer = PrimaryOrangeLight,
    secondary = SecondaryOrange,
    onSecondary = Color.Black,
    background = MainBackgroundLight,
    onBackground = PrimaryTextLight,
    surface = SecondaryBackgroundLight,
    onSurface = PrimaryTextLight,
    surfaceVariant = CardBackgroundLight,
    onSurfaceVariant = SecondaryTextLight,
    outline = CardBorderLight
)

@Composable
fun GymFinderTheme(
    themeMode: ThemeMode = ThemeMode.DARK,
    content: @Composable () -> Unit
) {
    val isDark = when (themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    val colorScheme = if (isDark) GymFinderDarkColorScheme else GymFinderLightColorScheme
    val context = LocalContext.current

    SideEffect {
        val activity = context as? ComponentActivity
        activity?.enableEdgeToEdge(
            statusBarStyle = if (isDark) {
                SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
            } else {
                SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT)
            },
            navigationBarStyle = if (isDark) {
                SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
            } else {
                SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT)
            }
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

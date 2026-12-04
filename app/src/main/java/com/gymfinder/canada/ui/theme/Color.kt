package com.gymfinder.canada.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Dark Theme Palette
val MainBackgroundDark = Color(0xFF0B0F14)
val SecondaryBackgroundDark = Color(0xFF151B23)
val CardBackgroundDark = Color(0xFF1D2530)
val PrimaryTextDark = Color(0xFFFFFFFF)
val SecondaryTextDark = Color(0xFFA8B3C2)
val CardBorderDark = Color(0xFF26303E)

// Light Theme Palette
val MainBackgroundLight = Color(0xFFF5F7FA)
val SecondaryBackgroundLight = Color(0xFFFFFFFF)
val CardBackgroundLight = Color(0xFFFFFFFF)
val PrimaryTextLight = Color(0xFF17212B)
val SecondaryTextLight = Color(0xFF64748B)
val CardBorderLight = Color(0xFFE2E8F0)

// Dynamic Theme-Aware Palette Accessors
val MainBackground: Color
    @Composable
    get() = MaterialTheme.colorScheme.background

val SecondaryBackground: Color
    @Composable
    get() = MaterialTheme.colorScheme.surface

val CardBackground: Color
    @Composable
    get() = MaterialTheme.colorScheme.surfaceVariant

val PrimaryText: Color
    @Composable
    get() = MaterialTheme.colorScheme.onBackground

val SecondaryText: Color
    @Composable
    get() = MaterialTheme.colorScheme.onSurfaceVariant

val CardBorder: Color
    @Composable
    get() = MaterialTheme.colorScheme.outline

val PrimaryOrange = Color(0xFFFF6B35)
val PrimaryOrangeLight = Color(0xFFE85A24)
val SecondaryOrange = Color(0xFFFF9A63)
val DarkOrangeAccent = Color(0xFF3D1F17)

val SuccessGreen = Color(0xFF39C98A)
val NavUnselected = Color(0xFF7A8699)

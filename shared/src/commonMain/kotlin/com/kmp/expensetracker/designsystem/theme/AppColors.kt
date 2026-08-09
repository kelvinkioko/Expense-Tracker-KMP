package com.kmp.expensetracker.designsystem.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal val LightAppColors = lightColorScheme(
    primary = Color(0xFFE96F5F),
    onPrimary = Color.White,
    secondary = Color(0xFF147D8C),
    tertiary = Color(0xFFA77A0B),
    background = Color(0xFFF4F8F8),
    onBackground = Color(0xFF10272B),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF10272B),
    surfaceVariant = Color(0xFFE8F0F1),
    onSurfaceVariant = Color(0xFF607579),
    outline = Color(0xFFD9E4E5),
    outlineVariant = Color(0xFFD9E4E5),
    error = Color(0xFFBA1A1A),
)

internal val DarkAppColors = darkColorScheme(
    primary = Color(0xFFF99078),
    onPrimary = Color(0xFF123800),
    secondary = Color(0xFF8BCFE2),
    tertiary = Color(0xFFD1AC3D),
    background = Color(0xFF04161B),
    onBackground = Color(0xFFF4F7F7),
    surface = Color(0xFF0C282C),
    onSurface = Color(0xFFF4F7F7),
    surfaceVariant = Color(0xFF12363B),
    onSurfaceVariant = Color(0xFF8FA4A7),
    outline = Color(0xFF234146),
    outlineVariant = Color(0xFF234146),
    error = Color(0xFFFFB4AB),
)
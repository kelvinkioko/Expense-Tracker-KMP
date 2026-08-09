package com.kmp.expensetracker.designsystem.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal val LightAppColors = lightColorScheme(
    primary = Color(0xFF386A20),
    onPrimary = Color.White,
    secondary = Color(0xFF55624C),
    background = Color(0xFFFDFDF5),
    surface = Color(0xFFFDFDF5),
    error = Color(0xFFBA1A1A),
)

internal val DarkAppColors = darkColorScheme(
    primary = Color(0xFF9CD67D),
    onPrimary = Color(0xFF123800),
    secondary = Color(0xFFBDCBAF),
    background = Color(0xFF1A1C18),
    surface = Color(0xFF1A1C18),
    error = Color(0xFFFFB4AB),
)
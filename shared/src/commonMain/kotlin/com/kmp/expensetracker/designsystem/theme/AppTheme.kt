package com.kmp.expensetracker.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

@Composable
fun ExpenseTrackerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors = if (darkTheme) {
        DarkAppColors
    } else {
        LightAppColors
    }

    val typography = appTypography()

    CompositionLocalProvider(LocalAppSpacing provides DefaultAppSpacing) {
        MaterialTheme(
            colorScheme = colors,
            typography = typography,
            shapes = AppShapes,
            content = content,
        )
    }
}
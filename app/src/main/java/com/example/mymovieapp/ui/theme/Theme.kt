package com.example.mymovieapp.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import ui.theme.ThemeEventBus

data class ThemeBundle (
    val isDarkMode: Boolean,
//    val currentLanguage: String
)

@Composable
fun MainAppTheme(
    themeEventBus: ThemeEventBus,
    content: @Composable () -> Unit
) {
    val currentTheme = themeEventBus.currentSettings.collectAsState().value
    val colors = if (currentTheme.isDarkMode) lightPalette else lightPalette

    CompositionLocalProvider(
        LocalThemeColors provides colors,
        content = content
    )
}
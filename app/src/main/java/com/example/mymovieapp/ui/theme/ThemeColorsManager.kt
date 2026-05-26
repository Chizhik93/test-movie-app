package com.example.mymovieapp.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class ThemeColors(
    val colorPrimary: Color,
    val colorPrimaryDark: Color,
    val colorAccent: Color,

    val color_white: Color,
    val color_black: Color,
    val color_black_transparent_30: Color,
    val color_black_transparent_50: Color,
    val color_black_transparent_70: Color,

    val color_icon_favorite: Color,

    val app_main_color: Color,
    val app_background_color: Color,
    val app_bar_color: Color,
    val main_color_border: Color,
    val main_color_header: Color,
    val main_color_item_background: Color,

    val text_color_default: Color,
    val text_color_white: Color,
    val text_color_application: Color,
    val text_color_hint: Color,
    val text_color_gray: Color,

    val nav_bar_background_color: Color,
    val nav_bar_item_color: Color,
    val nav_bar_item_select_color: Color,
    )

object MainTheme {
    val colors: ThemeColors
        @Composable
        get() = LocalThemeColors.current
}

val LocalThemeColors = staticCompositionLocalOf<ThemeColors> {
    error("No colors provided")
}
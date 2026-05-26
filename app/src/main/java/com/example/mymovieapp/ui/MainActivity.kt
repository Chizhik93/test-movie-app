package com.example.mymovieapp.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mymovieapp.ui.navigation.Destination
import com.example.mymovieapp.ui.screens.mainScreen.MainScreen
import com.example.mymovieapp.ui.screens.moviScreen.MovieScreen
import com.example.mymovieapp.ui.screens.moviesScreen.MoviesScreen
import com.example.mymovieapp.ui.theme.MainAppTheme
import com.example.mymovieapp.ui.theme.MainTheme
import dagger.hilt.android.AndroidEntryPoint
import ui.theme.LocalThemeEventBus

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContent {
            val themeEventBus = LocalThemeEventBus.current
            val isDarkMode = isSystemInDarkTheme()
            MainAppTheme(themeEventBus) {
                val statusBarLight = MainTheme.colors.main_color_header.toArgb()
                val statusBarDark = MainTheme.colors.main_color_header.toArgb()
                enableEdgeToEdge(
                    statusBarStyle =
                        if (!isDarkMode) {
                            SystemBarStyle.light(statusBarLight, statusBarDark)
                        } else {
                            SystemBarStyle.dark(statusBarDark)
                        }
                )
                Surface(
                    modifier = Modifier.fillMaxWidth().clickable(false) {}.navigationBarsPadding(),
                    color = MainTheme.colors.app_background_color
                ){
                    Navigation()
                }
            }
        }
    }
}

@Composable
private fun Navigation(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Destination.MainScreen
    ){
        composable<Destination.MainScreen> {
            MainScreen(navController = navController)
        }

        composable<Destination.MovieScreen> {
            MovieScreen(
                onBack = {navController.popBackStack()}
            )
        }
    }
}
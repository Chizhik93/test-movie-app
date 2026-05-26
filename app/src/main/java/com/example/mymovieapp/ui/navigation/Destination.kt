package com.example.mymovieapp.ui.navigation

import kotlinx.serialization.Serializable


@Serializable
sealed class Destination() {
    @Serializable
    data object MainScreen: Destination()
    @Serializable
    data object MoviesScreen: Destination()
    @Serializable
    data class MovieScreen(val movieId: Int): Destination()
    @Serializable
    data object FavoriteScreen: Destination()
    @Serializable
    data object SettingsScreen: Destination()
}
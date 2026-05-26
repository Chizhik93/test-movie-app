package com.example.shared.database.repository

import com.example.shared.models.FavoriteMovie
import kotlinx.coroutines.flow.Flow

interface FavoriteRepository {
    fun observeFavoriteMovies(): Flow<List<FavoriteMovie>>
    suspend fun insertFavoriteMovie(favoriteMovie: FavoriteMovie)
    suspend fun getFavoriteMovie(movieId: Int): FavoriteMovie?
    suspend fun deleteFavoriteMovie(movieId: Int)
}
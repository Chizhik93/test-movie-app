package com.example.shared.database.repository

import com.example.shared.database.Database
import com.example.shared.models.FavoriteMovie
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

class FavoriteRepositoryImpl @Inject constructor(
    database: Database,
) : FavoriteRepository {
    private val favoriteDao = database.favoriteDao

    override fun observeFavoriteMovies(): Flow<List<FavoriteMovie>> =
        favoriteDao.getFavoriteMovies()

    override suspend fun insertFavoriteMovie(favoriteMovie: FavoriteMovie) =
        withContext(Dispatchers.IO) {
            favoriteDao.insertFavoriteMovie(favoriteMovie)
        }

    override suspend fun getFavoriteMovie(movieId: Int): FavoriteMovie? =
        withContext(Dispatchers.IO) {
            return@withContext favoriteDao.getFavoriteMovie(movieId)
        }

    override suspend fun deleteFavoriteMovie(movieId: Int) =
        withContext(Dispatchers.IO) {
            favoriteDao.deleteFavoriteMovieById(movieId)
        }
}
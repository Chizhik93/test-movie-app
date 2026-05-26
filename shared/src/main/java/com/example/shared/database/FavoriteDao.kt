package com.example.shared.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.shared.models.FavoriteMovie
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {

    @Query("SELECT * FROM FavoriteMovie")
    fun getFavoriteMovies(): Flow<List<FavoriteMovie>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavoriteMovie(movie:FavoriteMovie)

    @Query("SELECT * FROM FavoriteMovie WHERE id LIKE :movieId")
    suspend fun getFavoriteMovie(movieId: Int): FavoriteMovie?

    @Query("DELETE FROM FavoriteMovie WHERE id = :movieId")
    suspend fun deleteFavoriteMovieById(movieId: Int)

}
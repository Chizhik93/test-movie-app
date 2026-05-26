package com.example.shared.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import com.example.shared.models.MovieResult
import kotlinx.coroutines.flow.Flow

@Dao
interface MoviesDao {

    @Query("SELECT * FROM Movies ORDER BY position ASC")
    fun observeMovies(): Flow<List<MovieResult>>

    @Upsert
    suspend fun upsertMovies(movies: List<MovieResult>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovies(movies: List<MovieResult>)

    @Query("SELECT * FROM Movies WHERE id LIKE :movieId")
    suspend fun getMovie(movieId: Int): MovieResult?

    @Query("DELETE FROM Movies")
    suspend fun clearMovies()

    @Query(" SELECT MAX(position) FROM Movies")
    suspend fun getMaxPosition(): Int?
}
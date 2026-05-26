package com.example.shared.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.shared.models.FavoriteMovie
import com.example.shared.models.MovieResult

@Database(
    entities = [MovieResult::class, FavoriteMovie::class],
    version = 1
)
@TypeConverters(Converters::class)
abstract class Database: RoomDatabase() {
    abstract val moviesDao: MoviesDao
    abstract val favoriteDao: FavoriteDao
}
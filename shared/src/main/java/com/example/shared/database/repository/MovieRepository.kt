package com.example.shared.database.repository

import com.example.shared.models.MovieResult
import com.example.shared.utils.ResponseResult
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    fun observeMovies(): Flow<List<MovieResult>>
    suspend fun loadMovies(page: Int): ResponseResult<List<MovieResult>>
    suspend fun getMovie(movieId: Int): MovieResult?
}
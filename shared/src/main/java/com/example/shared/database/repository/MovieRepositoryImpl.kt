package com.example.shared.database.repository

import com.example.shared.database.Database
import com.example.shared.network.api.ApiService
import com.example.shared.models.MovieResult
import com.example.shared.utils.ErrorData
import com.example.shared.utils.ResponseResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

class MovieRepositoryImpl(
    private val apiService: ApiService,
    database: Database,
) : MovieRepository {
    private val moviesDao = database.moviesDao

    override fun observeMovies(): Flow<List<MovieResult>> = moviesDao.observeMovies()

    override suspend fun loadMovies(page: Int): ResponseResult<List<MovieResult>> = withContext(
        Dispatchers.IO
    ) {
        try {
            apiService.loadMovies(page = page).apply {
                this.results?.let {

                }
                this.results?.let {
                    var currentPosition = moviesDao.getMaxPosition() ?: 0
                    val filterMoviesList = it.filterNotNull().map { movieResult ->
                        val local = moviesDao.getMovie(movieResult.id ?: 0)
                        if (local != null) {
                            movieResult.copy(
                                position = local.position
                            )
                        } else {
                            currentPosition++
                            movieResult.copy(
                                position = currentPosition
                            )
                        }

                    }
                    if (filterMoviesList.isNotEmpty() && page == 1) moviesDao.clearMovies()

                    moviesDao.upsertMovies(filterMoviesList)
                    return@withContext ResponseResult.Success(filterMoviesList)
                }
            }
            return@withContext ResponseResult.Success(listOf())
        } catch (e: HttpException) {
            val code = e.code()
            val errorBody = e.response()?.errorBody()?.string()
            val errorData = ErrorData(code = code, body = errorBody ?: "")
            return@withContext ResponseResult.Error(e, errorData)
        } catch (e: IOException) {
            return@withContext ResponseResult.Error(e, null)
        } catch (t: Throwable) {
            return@withContext ResponseResult.Error(t, null)
        }
    }

    override suspend fun getMovie(movieId: Int): MovieResult? =
        withContext(Dispatchers.IO) {
            return@withContext moviesDao.getMovie(movieId)
        }
}
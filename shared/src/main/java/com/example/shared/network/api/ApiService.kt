package com.example.shared.network.api

import com.example.shared.BuildConfig
import com.example.shared.models.MovieDto
import com.example.shared.utils.Endpoint
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET(Endpoint.MOVIE_ENDPOINT)
    suspend fun loadMovies(
        @Query("page") page: Int = 1,
        @Query("api_key") apiKey: String = BuildConfig.API_KEY,
    ): MovieDto
}
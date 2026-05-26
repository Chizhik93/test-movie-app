package com.example.shared.database.repository

import com.example.shared.database.Database
import com.example.shared.network.api.ApiService

class Repository(
    database: Database,
    apiService: ApiService,
) {
    val movieRepository = MovieRepositoryImpl(apiService = apiService, database = database)
    val favoriteRepository = FavoriteRepositoryImpl(database = database)
}
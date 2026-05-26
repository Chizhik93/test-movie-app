package com.example.shared.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.shared.utils.Endpoint

@Entity("FavoriteMovie")
data class FavoriteMovie(
    @PrimaryKey val id: Int,
    val genreIds: List<Int>,
    val backdropPath: String,
    val popularity: Double,
    val posterPath: String,
    val overview: String,
    val releaseDate: String,
    val title: String,
    val voteAverage: Double,
    val voteCount: Int
){
    val backdropUrl: String get()  = posterPath.takeIf { it.isNotEmpty() }.let { "${Endpoint.BACKDROP_BASE_URL}$it" }
    val posterUrl: String get()  = posterPath.takeIf { it.isNotEmpty() }.let { "${Endpoint.IMAGE_BASE_URL}$it" }
}

fun FavoriteMovie.asMovieResult() = MovieResult(
    id = id,
    genreIds = genreIds,
    backdropPath = backdropPath,
    popularity = popularity,
    posterPath = posterPath,
    overview = overview,
    releaseDate = releaseDate,
    title = title,
    voteAverage = voteAverage,
    voteCount = voteCount
)
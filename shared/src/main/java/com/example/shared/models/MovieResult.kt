package com.example.shared.models


import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.shared.utils.Endpoint
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@Entity(
    tableName = "Movies",
)
data class MovieResult(
    @SerialName("adult")
    @ColumnInfo(name = "adult")
    val adult: Boolean? = true,

    @SerialName("backdrop_path")
    @ColumnInfo(name = "backdrop_path")
    val backdropPath: String? = null,

    @SerialName("genre_ids")
    @ColumnInfo("genre_ids")
    val genreIds: List<Int?>? = null,

    @SerialName("id")
    @PrimaryKey val id: Int? = 0,

    @SerialName("original_language")
    @ColumnInfo(name = "original_language")
    val originalLanguage: String? = "",

    @SerialName("original_title")
    @ColumnInfo(name = "original_title")
    val originalTitle: String? = "",

    @SerialName("overview")
    @ColumnInfo(name = "overview")
    val overview: String? = "",

    @SerialName("popularity")
    @ColumnInfo(name = "popularity")
    val popularity: Double? = 0.0,

    @SerialName("poster_path")
    @ColumnInfo(name = "poster_path")
    val posterPath: String? = null,

    @SerialName("release_date")
    @ColumnInfo(name = "release_date")
    val releaseDate: String? = "",

    @SerialName("title")
    @ColumnInfo(name = "title")
    val title: String? = "",

    @SerialName("video")
    @ColumnInfo(name = "video")
    val video: Boolean? = false,

    @SerialName("vote_average")
    @ColumnInfo(name = "vote_average")
    val voteAverage: Double? = 0.0,

    @SerialName("vote_count")
    @ColumnInfo(name = "vote_count")
    val voteCount: Int? = 0,

    @ColumnInfo(name = "position")
    val position: Int = 0,
){
    val backdropUrl: String get()  = posterPath?.takeIf { it.isNotBlank() }?.let { "${Endpoint.BACKDROP_BASE_URL}$it" } ?: ""
    val posterUrl: String get()  = posterPath?.takeIf { it.isNotBlank() }?.let { "${Endpoint.IMAGE_BASE_URL}$it" } ?: ""
}

fun MovieResult.asFavoriteMovie() = FavoriteMovie(
    id = id ?: 0,
    genreIds = genreIds?.filterNotNull() ?: listOf(),
    backdropPath = backdropPath ?: "",
    popularity = popularity ?: 0.0,
    posterPath = posterPath ?: "",
    overview = overview ?: "",
    releaseDate = releaseDate ?: "",
    title = title ?: "",
    voteAverage = voteAverage ?: 0.0,
    voteCount = voteCount ?: 0
)
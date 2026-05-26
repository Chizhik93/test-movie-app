package com.example.mymovieapp.ui.screens.moviScreen

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.mymovieapp.ui.navigation.Destination
import com.example.shared.database.repository.MovieRepository
import com.example.shared.database.repository.Repository
import com.example.shared.models.MovieResult
import com.example.shared.models.asFavoriteMovie
import com.example.shared.models.asMovieResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class MovieState {
    data object Loading : MovieState()
    data class Success(val movie: MovieResult) : MovieState()
    data class Error(val message: String) : MovieState()
}

@HiltViewModel
class MovieVM @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: Repository,
) : ViewModel() {
    private val route = savedStateHandle.toRoute<Destination.MovieScreen>()
    private val movieId = route.movieId
    val favoriteMovies = repository.favoriteRepository.observeFavoriteMovies().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    private val _state: MutableStateFlow<MovieState> = MutableStateFlow(MovieState.Loading)
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val movie = repository.movieRepository.getMovie(movieId)
                ?: repository.favoriteRepository.getFavoriteMovie(movieId)?.asMovieResult()
            if (movie != null){
                _state.value = MovieState.Success(movie)
            } else {
                _state.value = MovieState.Error("OOPS!!!")
            }
        }
    }

    fun onFavoriteClick(movie: MovieResult, isFavoriteMove: Boolean) {
        viewModelScope.launch {
            if (isFavoriteMove) {
                repository.favoriteRepository.deleteFavoriteMovie(movie.id ?: 0)
            } else {
                repository.favoriteRepository.insertFavoriteMovie(movie.asFavoriteMovie())
            }

        }
    }
}
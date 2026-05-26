package com.example.mymovieapp.ui.screens.moviesScreen

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shared.models.FavoriteMovie
import com.example.shared.database.repository.Repository
import com.example.shared.models.MovieResult
import com.example.shared.models.asFavoriteMovie
import com.example.shared.utils.ResponseResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class MoviesState {
    data object Loading : MoviesState()
    data object Success : MoviesState()
    data class Error(val message: String, val isEmpty: Boolean = false) : MoviesState()
}

@HiltViewModel
class MoviesVM @Inject constructor(
    private val repository: Repository
) : ViewModel() {

    private val _state: MutableStateFlow<MoviesState> = MutableStateFlow(MoviesState.Loading)
    val state = _state.asStateFlow()
    var movies = repository.movieRepository.observeMovies().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    var favoriteMovies = repository.favoriteRepository.observeFavoriteMovies().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    private var currentPage = 1
    private var lastPage = false
    val moreLoading = mutableStateOf(false)

    init {
        viewModelScope.launch {

        }

        loadMovies()
    }

    fun loadMovies() {
        viewModelScope.launch {
            when (val responseResult = repository.movieRepository.loadMovies(currentPage)) {
                is ResponseResult.Error -> {

                }

                is ResponseResult.Success -> {
                    val movieList = responseResult.data as? List<MovieResult?>
                    if (!movieList.isNullOrEmpty()) {
                        currentPage++
                    }
                    _state.value = MoviesState.Success
                }
            }

        }
    }

    fun loadMoreMovies() {
        if (lastPage || moreLoading.value) return
        moreLoading.value = true
        viewModelScope.launch {
            when (val responseResult = repository.movieRepository.loadMovies(currentPage)) {
                is ResponseResult.Error -> {
                    moreLoading.value = false
                }

                is ResponseResult.Success -> {
                    moreLoading.value = false
                    val movieList = responseResult.data as? List<MovieResult?>
                    if (movieList.isNullOrEmpty()) {
                        lastPage = true
                    } else {
                        currentPage++
                    }
                }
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
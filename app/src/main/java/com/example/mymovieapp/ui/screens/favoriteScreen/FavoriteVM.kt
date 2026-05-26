package com.example.mymovieapp.ui.screens.favoriteScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shared.models.FavoriteMovie
import com.example.shared.database.repository.FavoriteRepository
import com.example.shared.database.repository.MovieRepository
import com.example.shared.database.repository.Repository
import com.example.shared.models.MovieResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class FavoriteState{
    data object Loading: FavoriteState()
    data class Success(val data: List<FavoriteMovie>): FavoriteState()
}

@HiltViewModel
class FavoriteVM @Inject constructor(
    val repository: Repository,
): ViewModel() {

    var favoriteMovies = repository.favoriteRepository.observeFavoriteMovies().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )


    fun onDeleteFavoriteMovie(movieId: Int){
        viewModelScope.launch {
            repository.favoriteRepository.deleteFavoriteMovie(movieId)
        }
    }
}
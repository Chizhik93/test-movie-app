package com.example.mymovieapp.ui.screens.mainScreen

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.mymovieapp.ui.view.MainTabs
import com.example.shared.database.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainVM @Inject constructor() : ViewModel() {
    private val _currentTab: MutableState<MainTabs> = mutableStateOf(MainTabs.MoviesTab)
    val currentTab get() = _currentTab.value

    fun onSelectedTab(tab: MainTabs){
        _currentTab.value = tab
    }
}
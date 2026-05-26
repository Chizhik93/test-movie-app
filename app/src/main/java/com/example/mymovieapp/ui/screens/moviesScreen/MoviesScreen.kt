package com.example.mymovieapp.ui.screens.moviesScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.mymovieapp.R
import com.example.mymovieapp.ui.navigation.Destination
import com.example.mymovieapp.ui.theme.MainTheme
import com.example.mymovieapp.ui.view.FavoriteButtonIcon
import com.example.mymovieapp.ui.view.LoadImage
import com.example.mymovieapp.ui.view.LoadingState
import com.example.mymovieapp.ui.view.TopBar
import com.example.mymovieapp.ui.view.TopBarType
import com.example.shared.models.FavoriteMovie
import com.example.shared.models.MovieResult

@Composable
fun MoviesScreen(
    navController: NavHostController,
    viewModel: MoviesVM = hiltViewModel()
) {
    val state = viewModel.state.collectAsState()

    when (val value = state.value) {
        is MoviesState.Error -> {}
        MoviesState.Loading -> {
            LoadingState()
        }

        is MoviesState.Success -> {
            val moviesList = viewModel.movies.collectAsState().value
            val favoritesList = viewModel.favoriteMovies.collectAsState().value
            MoviesContent(
                moviesList = moviesList,
                favoritesList = favoritesList,
                loadMoreMovie = { viewModel.loadMoreMovies() },
                onFavoriteClick = { movieId, isFavoriteMove -> viewModel.onFavoriteClick(movieId, isFavoriteMove) },
            ) { movieId ->
                navController.navigate(Destination.MovieScreen(movieId))
            }
        }
    }
}

@Composable
private fun MoviesContent(
    moviesList: List<MovieResult>,
    favoritesList: List<FavoriteMovie>,
    loadMoreMovie: () -> Unit,
    onFavoriteClick: (MovieResult, Boolean) -> Unit,
    onMovieClick: (Int) -> Unit,
) {
    val listState = rememberLazyGridState()
    val currentPeoplesCount = moviesList.size
    val lastDisplayedIndex = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0

    if (lastDisplayedIndex >= currentPeoplesCount - 10) loadMoreMovie.invoke()
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        TopBar(
            TopBarType.Main(title = stringResource(R.string.main_title)),
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 4.dp, bottom = 8.dp, start = 8.dp, end = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(moviesList.size, key = { moviesList[it].position }) {
                val movie = moviesList[it]
                val isFavoriteMovie = favoritesList.map { favoriteMovie ->
                    favoriteMovie.id
                }.contains(movie.id)

                val imageUrl = movie.backdropUrl.ifEmpty { movie.posterUrl }

                MovieItem(
                    title = movie.title ?: "",
                    releaseDate = movie.releaseDate ?: "",
                    rating = movie.voteAverage ?: 0.0,
                    imageUrl = imageUrl,
                    isFavoriteMovie = isFavoriteMovie,
                    onFavoriteClick = { onFavoriteClick(movie, isFavoriteMovie) },
                ) { onMovieClick(movie.id ?: 0) }
            }
        }
    }
}

@Composable
fun MovieItem(
    title: String,
    releaseDate: String,
    rating: Double,
    imageUrl: String,
    isFavoriteMovie: Boolean = false,
    onFavoriteClick: () -> Unit,
    onMovieClick: () -> Unit,
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(MainTheme.colors.main_color_item_background)
            .aspectRatio(1f / 1.2f)
            .clickable { onMovieClick.invoke() },
    ) {
        LoadImage(imageUrl = imageUrl)

        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .height(38.dp)
                .padding(top = 8.dp, start = 8.dp)
                .background(
                    color = MainTheme.colors.color_black_transparent_50,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = "rating_star",
                    modifier = Modifier.size(16.dp),
                    tint = MainTheme.colors.color_icon_favorite
                )

                Text(
                    text = "%.1f".format(rating),
                    modifier = Modifier.padding(start = 8.dp),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = MainTheme.colors.text_color_white
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(vertical = 8.dp)
                .background(color = MainTheme.colors.color_black_transparent_50),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                modifier = Modifier.padding(horizontal = 8.dp),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                overflow = TextOverflow.Ellipsis,
                color = MainTheme.colors.text_color_white,
                maxLines = 1,
            )

            Text(
                text = releaseDate,
                modifier = Modifier.padding(horizontal = 8.dp),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                color = MainTheme.colors.text_color_white,
            )
        }

        FavoriteButtonIcon(
            modifier = Modifier.align(Alignment.TopEnd),
            isFavoriteItem = isFavoriteMovie,
            onFavoriteClick = onFavoriteClick
        )
    }
}
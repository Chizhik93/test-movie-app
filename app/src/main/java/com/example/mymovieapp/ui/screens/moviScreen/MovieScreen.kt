package com.example.mymovieapp.ui.screens.moviScreen

import android.R.attr.text
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mymovieapp.ui.theme.MainTheme
import com.example.mymovieapp.ui.view.FavoriteButtonIcon
import com.example.mymovieapp.ui.view.LoadImage
import com.example.mymovieapp.ui.view.LoadingState
import com.example.mymovieapp.ui.view.StarsRatingBar
import com.example.mymovieapp.ui.view.TopBar
import com.example.mymovieapp.ui.view.TopBarType

@Composable
fun MovieScreen(
    onBack: () -> Unit,
    viewModel: MovieVM = hiltViewModel()
) {
    val state = viewModel.state.collectAsStateWithLifecycle()
    when (val value = state.value) {
        is MovieState.Error -> {}
        MovieState.Loading -> LoadingState()
        is MovieState.Success -> {
            val movie = value.movie
            val imageUrl = value.movie.backdropUrl.ifEmpty { movie.posterUrl }
            val favoritesList = viewModel.favoriteMovies.collectAsState().value
            val isFavoriteMovie = favoritesList.map { favoriteMovie ->
                favoriteMovie.id
            }.contains(movie.id)
            MovieContent(
                imageUrl = imageUrl,
                title = movie.title ?: "",
                releaseDate = movie.releaseDate ?: "",
                overview = movie.overview ?: "",
                rating = movie.voteAverage ?: 0.0,
                isFavoriteMovie = isFavoriteMovie,
                onFavoriteClick = { viewModel.onFavoriteClick(movie, isFavoriteMovie) },
                onBack = onBack
            )
        }
    }
}

@Composable
private fun MovieContent(
    imageUrl: String,
    title: String,
    releaseDate: String,
    overview: String,
    rating: Double,
    isFavoriteMovie: Boolean,
    onFavoriteClick: () -> Unit,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .statusBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopBar(
            topBarType = TopBarType.Default(title = title),
            onBackClick = onBack
        )
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth(0.6f)
                .clip(RoundedCornerShape(8.dp))
        ) {
            LoadImage(imageUrl = imageUrl, contentScale = ContentScale.FillWidth)

            FavoriteButtonIcon(
                modifier = Modifier.align(Alignment.TopEnd),
                isFavoriteItem = isFavoriteMovie,
                onFavoriteClick = onFavoriteClick
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = title,
            color = MainTheme.colors.text_color_default,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        Text(
            text = releaseDate,
            color = MainTheme.colors.text_color_default,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        StarsRatingBar(
            modifier = Modifier.padding(horizontal = 16.dp),
            rating = rating
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = overview,
            color = MainTheme.colors.text_color_default,
            textAlign = TextAlign.Start,
            fontWeight = FontWeight.Medium,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}
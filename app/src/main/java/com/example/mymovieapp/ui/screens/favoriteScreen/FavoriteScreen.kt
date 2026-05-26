package com.example.mymovieapp.ui.screens.favoriteScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.mymovieapp.ui.view.FavoriteButtonIcon
import com.example.mymovieapp.ui.view.LoadImage
import com.example.mymovieapp.ui.view.StarsRatingBar
import com.example.mymovieapp.ui.view.TopBar
import com.example.mymovieapp.ui.view.TopBarType
import com.example.shared.models.FavoriteMovie

@Composable
fun FavoriteScreen(
    navController: NavHostController,
    viewModel: FavoriteVM = hiltViewModel(),
) {
    val favoritesList = viewModel.favoriteMovies.collectAsState().value
    FavoriteContent(
        favoriteList = favoritesList,
        onFavoriteClick = { viewModel.onDeleteFavoriteMovie(it) }
    ) {
        navController.navigate(Destination.MovieScreen(it))
    }

}

@Composable
fun FavoriteContent(
    favoriteList: List<FavoriteMovie>,
    onFavoriteClick: (Int) -> Unit,
    onItemClick: (Int) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        TopBar(
            TopBarType.Main(title = stringResource(R.string.favorite_title)),
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            state = rememberLazyListState(),
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(favoriteList.size) {
                val favoriteMovie = favoriteList[it]
                val imageUrl = favoriteMovie.backdropUrl.ifEmpty { favoriteMovie.posterUrl }
                FavoriteItem(
                    title = favoriteMovie.title,
                    releaseDate = favoriteMovie.releaseDate,
                    overview = favoriteMovie.overview,
                    rating = favoriteMovie.voteAverage,
                    imageUrl = imageUrl,
                    onFavoriteClick = { onFavoriteClick(favoriteMovie.id) },
                    onItemClick = { onItemClick(favoriteMovie.id) }
                )
            }
        }
    }
}

@Composable
fun FavoriteItem(
    title: String,
    releaseDate: String,
    overview: String,
    rating: Double,
    imageUrl: String,
    onFavoriteClick: () -> Unit,
    onItemClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clickable {
                onItemClick.invoke()
            }
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .aspectRatio(1 / 1.2f)
                .clip(RoundedCornerShape(4.dp))
        ) {
            LoadImage(imageUrl)

            FavoriteButtonIcon(
                modifier = Modifier.align(Alignment.TopEnd),
                isFavoriteItem = true,
                onFavoriteClick = onFavoriteClick
            )
        }
        Column(
            modifier = Modifier.padding(start = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.Top)
        ) {
            Text(
                text = "$title $releaseDate",
                modifier = Modifier.padding(horizontal = 8.dp),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Start,
            )

            StarsRatingBar(rating = rating)

            Text(
                text = overview,
                modifier = Modifier.padding(horizontal = 8.dp),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Start,
                overflow = TextOverflow.Ellipsis,
                maxLines = 3
            )
        }
    }
}


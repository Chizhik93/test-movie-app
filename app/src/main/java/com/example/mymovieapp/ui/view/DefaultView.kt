package com.example.mymovieapp.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.StarHalf
import androidx.compose.material.icons.filled.BookmarkAdded
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mymovieapp.R
import com.example.mymovieapp.ui.theme.MainTheme

sealed class TopBarType{
    data class Default(val title: String) : TopBarType()
    data class Main(val title: String) : TopBarType()
}

@Composable
fun TopBar(
    topBarType: TopBarType,
    background: Color = MainTheme.colors.main_color_header,
    onBackClick: () -> Unit = {},
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(background)
    ) {

        when (topBarType) {
            is TopBarType.Main -> {
                Text(
                    text = topBarType.title,
                    modifier = Modifier.align(Alignment.Center),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace,
                    color = MainTheme.colors.text_color_white,
                    textAlign = TextAlign.Center
                )
            }

            is TopBarType.Default -> {
                Row(
                    Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painterResource(R.drawable.ic_back_arrow),
                        modifier = Modifier
                            .fillMaxHeight()
                            .padding(horizontal = 16.dp)
                            .clickable { onBackClick.invoke() },
                        contentDescription = null,
                        colorFilter = ColorFilter.tint(MainTheme.colors.color_white)
                    )
                    Text(
                        text = topBarType.title,
                        modifier = Modifier.padding(horizontal = 16.dp),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        overflow = TextOverflow.Ellipsis,
                        color = MainTheme.colors.text_color_white,
                        textAlign = TextAlign.Start
                    )
                }
            }
        }
    }
}

@Composable
fun LoadingState(color: Color = MainTheme.colors.app_main_color) {
    Box(Modifier.fillMaxSize()) {
        CircularProgressIndicator(
            modifier = Modifier.align(Alignment.Center), color = color
        )
    }
}

@Composable
fun FavoriteButtonIcon(
    modifier: Modifier,
    isFavoriteItem: Boolean,
    onFavoriteClick: () -> Unit,
){
    Box(
        modifier = modifier
            .padding(8.dp)
            .clickable { onFavoriteClick.invoke() },
        contentAlignment = Alignment.Center
    ) {
        val colorTint =
            if (isFavoriteItem) MainTheme.colors.color_icon_favorite else MainTheme.colors.color_white
        val favoriteIcon = if (isFavoriteItem) Icons.Filled.BookmarkAdded else Icons.Filled.BookmarkBorder
        Icon(
            imageVector = favoriteIcon,
            modifier = Modifier.size(24.dp),
            contentDescription = "ic_favorite",
            tint = colorTint
        )
    }
}

@Composable
fun StarsRatingBar(
    modifier: Modifier = Modifier,
    rating: Double,
) {
    val starsCount = 10

    @Composable
    fun StarItem(star: ImageVector, starColor: Color){
        Icon(
            imageVector = star,
            contentDescription = null,
            modifier = Modifier.size(16.dp),
            tint = starColor
        )
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        for (i in 1..starsCount) {
            when {
                i <= rating.toInt() -> {
                    StarItem(
                        star = Icons.Filled.Star,
                        starColor = MainTheme.colors.color_icon_favorite
                    )
                }

                i == rating.toInt() + 1 && rating % 1 != 0.0 -> {
                    StarItem(
                        star = Icons.AutoMirrored.Filled.StarHalf,
                        starColor = MainTheme.colors.color_icon_favorite
                    )
                }

                else -> {
                    StarItem(
                        star = Icons.Filled.Star,
                        starColor = MainTheme.colors.text_color_gray
                    )
                }
            }
        }

        Text(
            text = "%.1f".format(rating),
            modifier = Modifier.padding(start = 8.dp),
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}
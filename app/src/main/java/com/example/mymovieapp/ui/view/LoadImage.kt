package com.example.mymovieapp.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import com.example.mymovieapp.R
import com.example.mymovieapp.ui.theme.MainTheme

@Composable
fun LoadImage(
    imageUrl: String,
    contentScale: ContentScale = ContentScale.Crop
){
    val model = ImageRequest.Builder(LocalContext.current)
        .allowHardware(false)
        .data(imageUrl)
        .build()

    SubcomposeAsyncImage (
        model = model,
        contentDescription = imageUrl,
        loading = {
            LoadingState(color = MainTheme.colors.color_white)
        },
        success = {
            Image(
                painter = it.painter,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = contentScale
            )
        },
        error = {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ){
                Image(
                    painter = painterResource(R.drawable.ic_placeholder),
                    contentDescription = "ic_placeholder",
                    contentScale = ContentScale.Fit
                )
            }
        }
    )
}
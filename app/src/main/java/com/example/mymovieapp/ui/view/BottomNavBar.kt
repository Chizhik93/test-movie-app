package com.example.mymovieapp.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CollectionsBookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.sharp.CollectionsBookmark
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mymovieapp.R
import com.example.mymovieapp.ui.navigation.Destination
import com.example.mymovieapp.ui.theme.MainTheme


enum class MainTabs(val titleId: Int, val vector: ImageVector, val destination: Destination) {
    MoviesTab(titleId = R.string.main_title, vector = Icons.Default.Home, destination = Destination.MoviesScreen),
    FavoriteTab(titleId = R.string.favorite_title, vector = Icons.Default.CollectionsBookmark, destination = Destination.FavoriteScreen),
//    SettingsTab(titleId = R.string.settings_title, vector = Icons.Default.Settings, destination = Destination.SettingsScreen),
}

@Composable
fun BottomNavBar(
    currentTab: MainTabs,
    onClick: (MainTabs) -> Unit,
) {

    @Composable
    fun BottomNavItem(
        titleId: Int,
        vector: ImageVector,
        isSelected: Boolean,
        onClick: () -> Unit,
    ) {
        val tint =
            if (isSelected) MainTheme.colors.nav_bar_item_select_color else MainTheme.colors.nav_bar_item_color
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(4.dp),
                verticalArrangement = Arrangement.SpaceAround,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = vector,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = tint
                )
                /*Image(
                    painter = painterResource(drawableId),
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(tint)
                )*/
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(titleId),
                    color = tint,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                    fontSize = 12.sp
                )
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(MainTheme.colors.nav_bar_background_color),
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            BottomNavItem(
                titleId = MainTabs.MoviesTab.titleId,
                vector = MainTabs.MoviesTab.vector,
                isSelected = currentTab == MainTabs.MoviesTab
            ) { onClick.invoke(MainTabs.MoviesTab) }
            BottomNavItem(
                titleId = MainTabs.FavoriteTab.titleId,
                vector = MainTabs.FavoriteTab.vector,
                isSelected = currentTab == MainTabs.FavoriteTab
            ) { onClick.invoke(MainTabs.FavoriteTab) }
            /*BottomNavItem(
                titleId = MainTabs.SettingsTab.titleId,
                drawableId = MainTabs.SettingsTab.drawableId,
                isSelected = currentTab == MainTabs.SettingsTab
            ) { onClick.invoke(MainTabs.SettingsTab) }*/
        }
    }
}
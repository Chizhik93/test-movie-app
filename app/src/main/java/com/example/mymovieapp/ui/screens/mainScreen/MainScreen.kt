package com.example.mymovieapp.ui.screens.mainScreen

import android.R.attr.enabled
import android.R.attr.label
import android.net.http.SslCertificate.restoreState
import android.net.http.SslCertificate.saveState
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.mymovieapp.ui.navigation.Destination
import com.example.mymovieapp.ui.screens.favoriteScreen.FavoriteScreen
import com.example.mymovieapp.ui.screens.moviesScreen.MoviesScreen
import com.example.mymovieapp.ui.theme.MainTheme
import com.example.mymovieapp.ui.view.BottomNavBar
import com.example.mymovieapp.ui.view.MainTabs


@Composable
fun MainScreen(
    navController: NavHostController,
    viewModel: MainVM = hiltViewModel()
) {
    val currentTab = MainTabs.FavoriteTab.destination
    MainContent(
        navController = navController,
    ) { tab ->

        viewModel.onSelectedTab(tab)
    }
}

@Composable
private fun MainContent(
    navController: NavHostController,
    onSelectedTab: (MainTabs) -> Unit
) {
    val bottomBarNavController = rememberNavController()
    val currentDestination =
        bottomBarNavController.currentBackStackEntryAsState().value?.destination

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomAppBar(
                modifier = Modifier.height(64.dp),
                containerColor = MainTheme.colors.nav_bar_background_color
            ) {
                MainTabs.entries.forEach { tabs ->

                    val isSelected = currentDestination?.hierarchy?.any {
                        it.hasRoute(tabs.destination::class)
                    } == true

                    val tint =
                        if (isSelected) MainTheme.colors.nav_bar_item_select_color else MainTheme.colors.nav_bar_item_color
                    NavigationBarItem(
                        modifier = Modifier.defaultMinSize(42.dp),
                        selected = isSelected,
                        onClick = {
                            bottomBarNavController.navigate(tabs.destination) {
                                popUpTo(bottomBarNavController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = tabs.vector,
                                contentDescription = null,
                                modifier = Modifier.size(24.dp),
                                tint = tint
                            )
                        },
                        label = {
                            Text(
                                text = stringResource(tabs.titleId),
                                color = tint,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 12.sp
                            )
                        },
                    )
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = bottomBarNavController,
            startDestination = Destination.MoviesScreen,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<Destination.MoviesScreen> {
                MoviesScreen(navController)
            }
            composable<Destination.FavoriteScreen> {
                FavoriteScreen(navController)
            }
            /*composable<Destination.SettingsScreen> {

            }*/
        }
    }
}
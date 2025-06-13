package com.andres.rickandmorty.presentation.ui.homeScreen.nav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class HomeNavBarRoutes(val route: String, val label: String, val icon: ImageVector) {
    object Characters: HomeNavBarRoutes("characters", "Characters", Icons.Default.Person)
    object Episodes: HomeNavBarRoutes("episodes", "Episodes", Icons.Default.Menu)
    object Favorites: HomeNavBarRoutes("favorites", "Favorites", Icons.Default.FavoriteBorder)
}
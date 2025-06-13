package com.andres.rickandmorty.presentation.ui.homeScreen.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.andres.rickandmorty.presentation.ui.characters_screen.CharactersScreen

@Composable
fun HomeNavController(homeNavController: NavHostController){
    NavHost(
        navController = homeNavController,
        startDestination = HomeNavBarRoutes.Characters.route
    ){
        composable(HomeNavBarRoutes.Characters.route){
            CharactersScreen()
        }
        composable(HomeNavBarRoutes.Episodes.route){
            // TODO EpisodesScreen
        }
        composable(HomeNavBarRoutes.Favorites.route){
            // TODO FavoritesScreen
        }
    }
}
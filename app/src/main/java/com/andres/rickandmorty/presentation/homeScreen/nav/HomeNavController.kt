package com.andres.rickandmorty.presentation.homeScreen.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun HomeNavController(homeNavController: NavHostController){
    NavHost(
        navController = homeNavController,
        startDestination = HomeNavBarRoutes.Characters.route
    ){
        composable(HomeNavBarRoutes.Characters.route){
            // TODO CharactersScreen
        }
        composable(HomeNavBarRoutes.Episodes.route){
            // TODO EpisodesScreen
        }
        composable(HomeNavBarRoutes.Favorites.route){
            // TODO FavoritesScreen
        }
    }
}
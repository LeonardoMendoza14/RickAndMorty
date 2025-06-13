package com.andres.rickandmorty.presentation.homeScreen

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.andres.rickandmorty.presentation.homeScreen.HomeContent.HomeContent
import com.andres.rickandmorty.presentation.homeScreen.homeBottomBar.HomeBottomBar

@Composable
fun HomeScreen(navController: NavHostController){
    val homeNavController: NavHostController = rememberNavController()

    Scaffold(
        topBar = {},
        content = { paddingValues ->
            HomeContent(homeNavController = homeNavController, paddingValues)
        },
        bottomBar = { HomeBottomBar(homeNavController = homeNavController) }
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewHomeScreen(){
    HomeScreen(rememberNavController())
}
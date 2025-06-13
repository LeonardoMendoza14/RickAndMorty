package com.andres.rickandmorty.presentation.ui.homeScreen

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.andres.rickandmorty.presentation.ui.homeScreen.home_content.HomeContent
import com.andres.rickandmorty.presentation.ui.homeScreen.home_bottom_bar.HomeBottomBar
import com.andres.rickandmorty.presentation.ui.theme.colorBG

@Composable
fun HomeScreen(navController: NavHostController){
    val homeNavController: NavHostController = rememberNavController()

    Scaffold(
        topBar = {},
        content = { paddingValues ->
            HomeContent(homeNavController = homeNavController, paddingValues)
        },
        bottomBar = { HomeBottomBar(homeNavController = homeNavController) },
        containerColor = colorBG,

    )
}

@Preview(showBackground = true)
@Composable
fun PreviewHomeScreen(){
    HomeScreen(rememberNavController())
}
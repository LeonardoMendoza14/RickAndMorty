package com.andres.rickandmorty.presentation.homeScreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.andres.rickandmorty.navigation.AppNavigation

@Composable
fun HomeScreen(navController: NavHostController){
    Scaffold(
        topBar = {},
        content = { paddingValues ->
            Text(text = "Home")
        },
        bottomBar = {}
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewHomeScreen(){
    HomeScreen(rememberNavController())
}
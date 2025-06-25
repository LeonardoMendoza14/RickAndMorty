package com.andres.rickandmorty.presentation.ui.characters_screen.nav

sealed class CharactersRoutes(val route: String) {
    object CharacterDetail: CharactersRoutes("characterDetail/{id}"){
        fun createRoute(id:Int) = "characterDetail/$id"
    }
}
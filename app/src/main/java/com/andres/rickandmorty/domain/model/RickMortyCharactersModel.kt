package com.andres.rickandmorty.domain.model

data class RickMortyCharactersModel(
    var id: Int,
    var name: String,
    var status: String,
    var gender: String,
    var image: String,
    var url: String
)
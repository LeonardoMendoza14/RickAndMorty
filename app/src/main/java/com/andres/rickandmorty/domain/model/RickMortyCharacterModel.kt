package com.andres.rickandmorty.domain.model

import androidx.compose.runtime.MutableState
import com.andres.rickandmorty.data.rickMortyApiService.character.rickMortyCharacterResponse.RickMortyLocationResponse

data class RickMortyCharacterModel(
    var id: Int,
    var name: String,
    var status: String,
    var species: String,
    var type: String,
    var gender: String,
    var origin: RickMortyLocationResponse,
    var location: RickMortyLocationResponse,
    var image: String,
    var episode: List<String>,
    var url: String,
    var created: String
)

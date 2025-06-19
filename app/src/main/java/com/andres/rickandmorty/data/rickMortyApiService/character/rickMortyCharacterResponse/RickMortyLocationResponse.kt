package com.andres.rickandmorty.data.rickMortyApiService.character.rickMortyCharacterResponse

import com.google.gson.annotations.SerializedName

data class RickMortyLocationResponse(
    @SerializedName("name") val name: String,
    @SerializedName("url") val url: String
)

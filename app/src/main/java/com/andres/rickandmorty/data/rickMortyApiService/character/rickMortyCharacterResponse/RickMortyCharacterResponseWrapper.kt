package com.andres.rickandmorty.data.rickMortyApiService.character.rickMortyCharacterResponse

import com.google.gson.annotations.SerializedName

data class RickMortyCharacterResponseWrapper(
    @SerializedName("id") var id: Int,
    @SerializedName("name") var name: String,
    @SerializedName("status") var status: String,
    @SerializedName("species") var species: String,
    @SerializedName("type") var type: String,
    @SerializedName("gender") var gender: String,
    @SerializedName("origin") var origin: RickMortyLocationResponse,
    @SerializedName("location") var location: RickMortyLocationResponse,
    @SerializedName("image") var image: String,
    @SerializedName("episode") var episode: List<String>,
    @SerializedName("url") var url: String,
    @SerializedName("created") var created: String
)


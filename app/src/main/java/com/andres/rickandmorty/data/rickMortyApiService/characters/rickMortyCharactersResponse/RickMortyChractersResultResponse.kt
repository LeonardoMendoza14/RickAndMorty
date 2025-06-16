package com.andres.rickandmorty.data.rickMortyApiService.characters.rickMortyCharactersResponse

import com.google.gson.annotations.SerializedName

data class RickMortyChractersResultResponse(
    @SerializedName("id") var id: Int,
    @SerializedName("name") var name: String,
    @SerializedName("status") var status: String,
    @SerializedName("gender") var gender: String,
    @SerializedName("image") var image: String,
    @SerializedName("url") var url: String
)

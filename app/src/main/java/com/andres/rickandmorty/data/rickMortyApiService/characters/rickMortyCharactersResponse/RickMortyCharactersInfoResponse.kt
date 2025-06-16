package com.andres.rickandmorty.data.rickMortyApiService.characters.rickMortyCharactersResponse

import com.google.gson.annotations.SerializedName

data class RickMortyCharactersInfoResponse(
    @SerializedName("count") var count: Int,
    @SerializedName("pages") var pages: Int,
    @SerializedName("next") var next: String?,
    @SerializedName("prev") var prev: String?
)

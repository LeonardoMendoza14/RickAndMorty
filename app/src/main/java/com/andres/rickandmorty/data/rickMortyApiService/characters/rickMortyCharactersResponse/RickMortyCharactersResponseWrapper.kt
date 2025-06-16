package com.andres.rickandmorty.data.rickMortyApiService.characters.rickMortyCharactersResponse

import com.google.gson.annotations.SerializedName

data class RickMortyCharactersResponseWrapper(
    @SerializedName("info") var info: RickMortyCharactersInfoResponse,
    @SerializedName("results") var results: List<RickMortyChractersResultResponse>
)

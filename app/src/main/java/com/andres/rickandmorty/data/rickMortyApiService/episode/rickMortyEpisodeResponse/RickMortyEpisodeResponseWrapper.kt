package com.andres.rickandmorty.data.rickMortyApiService.episode.rickMortyEpisodeResponse

import com.google.gson.annotations.SerializedName

data class RickMortyEpisodeResponseWrapper(
    @SerializedName("info") var info: RickMortyEpisodeInfoResponse,
    @SerializedName("results") var results: List<RickMortyEpisodeResultResponse>
)

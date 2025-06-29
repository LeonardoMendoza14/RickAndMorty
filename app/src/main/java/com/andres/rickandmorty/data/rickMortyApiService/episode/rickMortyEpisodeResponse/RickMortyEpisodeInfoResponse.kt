package com.andres.rickandmorty.data.rickMortyApiService.episode.rickMortyEpisodeResponse

import com.google.gson.annotations.SerializedName

data class RickMortyEpisodeInfoResponse(
    @SerializedName("count") var count: Int,
    @SerializedName("pages") var pages: Int,
    @SerializedName("next") var next: String?,
    @SerializedName("prev") var prev: String?
)
package com.andres.rickandmorty.data.rickMortyApiService.episode.rickMortyEpisodeResponse

import com.google.gson.annotations.SerializedName

data class RickMortyEpisodeResultResponse(
    @SerializedName("id") var id: Int,
    @SerializedName("name") var name: String,
    @SerializedName("air_date") var air_date: String,
    @SerializedName("episode") var episode: String,
    @SerializedName("characters") var characters: List<String>,
    @SerializedName("url") var url: String,
    @SerializedName("created") var created: String
    )

package com.andres.rickandmorty.data.rickMortyApiService.episodes.rickMortyEpisodesResponse

import com.google.gson.annotations.SerializedName

data class RickMortyEpisodesResponseWrapper(
    @SerializedName("id") var id: Int,
    @SerializedName("name") var name: String,
    @SerializedName("air_date") var air_date: String,
    @SerializedName("characters") var characters: List<String>,
    @SerializedName("episode") var episode: String,
    @SerializedName("url") var url: String,
    @SerializedName("created") var created: String

    )
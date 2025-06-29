package com.andres.rickandmorty.domain.model

data class RickMortyEpisodeModel(
    val id: Int,
    val name: String,
    val airDate: String,
    val characters: List<String>,
    val episode: String,
    val url: String,
    val created: String
)

package com.andres.rickandmorty.domain.repository

import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel

interface RickMortyEpisodesRepository {
    suspend fun getEpisodesById(ids: String): List<RickMortyEpisodeModel>?
    suspend fun getEpisodeById(id: String): RickMortyEpisodeModel?
}
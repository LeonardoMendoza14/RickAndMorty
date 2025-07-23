package com.andres.rickandmorty.domain.repository

import androidx.paging.PagingData
import com.andres.rickandmorty.data.rickMortyApiService.episodes.rickMortyEpisodesResponse.RickMortyEpisodesByQueryResponseWrapper
import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel
import kotlinx.coroutines.flow.Flow

interface RickMortyEpisodesRepository {
    suspend fun getEpisodesById(ids: String): List<RickMortyEpisodeModel>?
    suspend fun getEpisodeById(id: String): RickMortyEpisodeModel?
    fun getEpisodesByQuery(query: String): Flow<PagingData<RickMortyEpisodeModel>>
}
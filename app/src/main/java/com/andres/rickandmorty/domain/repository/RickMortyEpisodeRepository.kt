package com.andres.rickandmorty.domain.repository

import androidx.paging.PagingData
import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel
import kotlinx.coroutines.flow.Flow

interface RickMortyEpisodeRepository {
    fun getEpisodes(): Flow<PagingData<RickMortyEpisodeModel>>
}
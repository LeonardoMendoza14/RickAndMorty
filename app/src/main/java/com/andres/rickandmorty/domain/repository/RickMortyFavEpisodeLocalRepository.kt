package com.andres.rickandmorty.domain.repository

import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel
import kotlinx.coroutines.flow.Flow

interface RickMortyFavEpisodeLocalRepository {

    fun getAllFavEpisodes(): Flow<List<RickMortyEpisodeModel>>

    fun getAllFavoriteEpisodeIds(): Flow<List<Int>>

    suspend fun insertFavEpisode(favEpisode: RickMortyEpisodeModel)

    suspend fun deleteFavEpisode(id: Int)

    suspend fun isEpisodeInDatabase(id: Int): Boolean

}
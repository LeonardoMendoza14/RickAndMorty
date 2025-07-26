package com.andres.rickandmorty.data.local.repositoryImpl

import com.andres.rickandmorty.data.local.dao.FavEpisodeDao
import com.andres.rickandmorty.data.mapper.toEntity
import com.andres.rickandmorty.data.mapper.toModel
import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel
import com.andres.rickandmorty.domain.repository.RickMortyFavEpisodeLocalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RickMortyFavEpisodeLocalRepositoryImpl @Inject constructor(
    private val dao: FavEpisodeDao
): RickMortyFavEpisodeLocalRepository {

    override fun getAllFavEpisodes(): Flow<List<RickMortyEpisodeModel>> {
        val response = dao.getAllFavEpisodes()
        return response.map { entity ->
            entity.map { it.toModel() }
        }
    }

    override fun getAllFavoriteEpisodeIds(): Flow<List<Int>> {
        return dao.getAllFavoriteEpisodeIds()
    }

    override suspend fun insertFavEpisode(favEpisode: RickMortyEpisodeModel) {
        dao.insertFavEpisode(favEpisode.toEntity())
    }

    override suspend fun deleteFavEpisode(id: Int) {
        dao.deleteFavEpisode(id)
    }

    override suspend fun isEpisodeInDatabase(id: Int): Boolean {
        return dao.isEpisodeInDatabase(id)
    }
}
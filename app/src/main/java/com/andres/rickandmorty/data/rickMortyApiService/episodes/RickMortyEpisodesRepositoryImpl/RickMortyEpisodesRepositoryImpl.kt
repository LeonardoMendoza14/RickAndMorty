package com.andres.rickandmorty.data.rickMortyApiService.episodes

import androidx.compose.foundation.pager.PageSize
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.andres.rickandmorty.data.rickMortyApiService.RickMortyApiService
import com.andres.rickandmorty.data.rickMortyApiService.episodes.RickMortyEpisodesRepositoryImpl
import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel
import com.andres.rickandmorty.domain.repository.RickMortyEpisodesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RickMortyEpisodesRepositoryImpl @Inject constructor(
    private val apiService: RickMortyApiService
) : RickMortyEpisodesRepository {

    companion object{
        const val PAGE_SIZE = 10
        const val PREFETCH_DISTANCE = 1
    }

    override suspend fun getEpisodesById(ids: String): List<RickMortyEpisodeModel>? {
        val response = apiService.getEpisodesByIds(ids)
        val body = response.body()

        return body?.map { it ->
            RickMortyEpisodeModel(
                id = it.id,
                name = it.name,
                airDate = it.air_date,
                characters = it.characters,
                episode = it.episode,
                url = it.url,
                created = it.created
            )
        }
    }

    override suspend fun getEpisodeById(id: String): RickMortyEpisodeModel? {
        val response = apiService.getEpisodeById(id)
        val body = response.body()

        return body?.let { it ->
            RickMortyEpisodeModel(
                id = it.id,
                name = it.name,
                airDate = it.air_date,
                characters = it.characters,
                episode = it.episode,
                url = it.url,
                created = it.created
            )
        }

    }

    override fun getEpisodesByQuery(query: String): Flow<PagingData<RickMortyEpisodeModel>> {
        return Pager(
            config = PagingConfig(
                pageSize = PAGE_SIZE,
                prefetchDistance = PREFETCH_DISTANCE
            ),
            pagingSourceFactory = { RickMortyEpisodesByPagingSourceFactory(apiService, query) }
        ).flow
    }
}

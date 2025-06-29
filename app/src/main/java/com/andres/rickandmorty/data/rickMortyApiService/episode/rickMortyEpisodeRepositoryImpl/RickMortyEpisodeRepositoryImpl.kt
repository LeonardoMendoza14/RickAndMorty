package com.andres.rickandmorty.data.rickMortyApiService.episode.rickMortyEpisodeRepositoryImpl

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.andres.rickandmorty.data.rickMortyApiService.RickMortyApiService
import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel
import com.andres.rickandmorty.domain.repository.RickMortyEpisodeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RickMortyEpisodeRepositoryImpl @Inject constructor(
    val apiService: RickMortyApiService
): RickMortyEpisodeRepository{

    companion object{
        const val PAGE_SIZE = 20
        const val PREFETCH_DISTANCE = 7
    }

    override fun getEpisodes(): Flow<PagingData<RickMortyEpisodeModel>> {
        return Pager(
            config = PagingConfig(pageSize = PAGE_SIZE, prefetchDistance = PREFETCH_DISTANCE),
            pagingSourceFactory = { RickMortyEpisodePagingSource(apiService) }
        ).flow
    }
}
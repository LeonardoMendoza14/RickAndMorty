package com.andres.rickandmorty.data.rickMortyApiService.characters.rickMortyCharactersRepositoryImpl

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.andres.rickandmorty.data.rickMortyApiService.RickMortyApiService
import com.andres.rickandmorty.domain.model.RickMortyCharactersModel
import com.andres.rickandmorty.domain.repository.RickMortyCharactersRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RickMortyCharactersRepositoryImpl @Inject constructor(
    val rickMortyApiService: RickMortyApiService
): RickMortyCharactersRepository {

    companion object{
        const val PAGE_SIZE = 20
        const val PREFETCH_DISTANCE = 7
    }

    override fun getCharacters(): Flow<PagingData<RickMortyCharactersModel>> {
        return Pager(
            config = PagingConfig(pageSize = PAGE_SIZE, prefetchDistance = PREFETCH_DISTANCE),
            pagingSourceFactory = { RickMortyCharactersPagingSource(rickMortyApiService) }
        ).flow

    }

    override fun getCharactersByQuery(query: String): Flow<PagingData<RickMortyCharactersModel>> {
        return Pager(
            config = PagingConfig(pageSize = PAGE_SIZE, prefetchDistance = PREFETCH_DISTANCE),
            pagingSourceFactory = { RickMortyCharacterQueryPagingSource(rickMortyApiService, query) }
        ).flow
    }
}
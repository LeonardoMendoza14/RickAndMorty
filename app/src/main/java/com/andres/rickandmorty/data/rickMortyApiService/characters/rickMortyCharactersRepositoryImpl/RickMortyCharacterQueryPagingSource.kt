package com.andres.rickandmorty.data.rickMortyApiService.characters.rickMortyCharactersRepositoryImpl

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.andres.rickandmorty.data.rickMortyApiService.RickMortyApiService
import com.andres.rickandmorty.domain.model.RickMortyCharactersModel
import java.io.IOException
import javax.inject.Inject

class RickMortyCharacterQueryPagingSource @Inject constructor(private val api: RickMortyApiService, private val query: String) :
    PagingSource<Int, RickMortyCharactersModel>() {
    override fun getRefreshKey(state: PagingState<Int, RickMortyCharactersModel>): Int? {
        return state.anchorPosition
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, RickMortyCharactersModel> {
        return try {
            val page: Int = params.key ?: 1
            val response = api.getCharactersByQuery(query, page)
            val characters = response.body()?.results ?: emptyList()
            val nextPage = if(response.body()?.info?.next != null) page + 1 else null
            val prevPage = if(page > 0) page - 1 else null

            LoadResult.Page(
                data = characters.map {
                    RickMortyCharactersModel(
                        id = it.id,
                        name = it.name,
                        status = it.status,
                        gender = it.gender,
                        image = it.image,
                        url = it.url
                    )
                },
                prevKey = prevPage,
                nextKey = nextPage
            )
        }catch (exception: IOException){
            LoadResult.Error(exception)

        }
    }
}
package com.andres.rickandmorty.data.rickMortyApiService.episodes

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.andres.rickandmorty.data.rickMortyApiService.RickMortyApiService
import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel
import java.io.IOException
import javax.inject.Inject

class RickMortyEpisodesByPagingSourceFactory @Inject constructor(private val api: RickMortyApiService, private val query: String):
PagingSource<Int, RickMortyEpisodeModel>(){
    override fun getRefreshKey(state: PagingState<Int, RickMortyEpisodeModel>): Int? {
        return state.anchorPosition
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, RickMortyEpisodeModel> {
        return try {
            val page = params.key ?: 1
            val response = api.getEpisodesByQuery(query, page)
            val episodes = response.body()?.toModel() ?: emptyList()
            val nextKey = if (response.body()?.info?.next == null) null else page + 1
            val prevKey = if (page > 0) page - 1 else null

            LoadResult.Page(
                data = episodes,
                prevKey = prevKey,
                nextKey = nextKey
            )

        }catch (exception: IOException){
            LoadResult.Error(exception)
        }
    }

}
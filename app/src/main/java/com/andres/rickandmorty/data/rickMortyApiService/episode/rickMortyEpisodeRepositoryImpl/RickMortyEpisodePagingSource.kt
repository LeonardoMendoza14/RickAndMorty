package com.andres.rickandmorty.data.rickMortyApiService.episode.rickMortyEpisodeRepositoryImpl

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.andres.rickandmorty.data.rickMortyApiService.RickMortyApiService
import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel
import java.io.IOException
import javax.inject.Inject

class RickMortyEpisodePagingSource @Inject constructor( val apiService: RickMortyApiService): PagingSource<Int, RickMortyEpisodeModel>() {
    override fun getRefreshKey(state: PagingState<Int, RickMortyEpisodeModel>): Int? {
        return state.anchorPosition
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, RickMortyEpisodeModel> {
        return try{
            val page = params.key ?: 1
            val response = apiService.getEpisodes(page)
            val episodes = response.body()?.results ?: emptyList()
            val nextPage = if (response.body()?.info?.next != null) page + 1 else null
            val prevPage = if (page > 1) page - 1 else null

            LoadResult.Page(
                prevKey = prevPage,
                nextKey = nextPage,
                data = episodes.map {
                    RickMortyEpisodeModel(
                        id = it.id,
                        name = it.name,
                        airDate = it.air_date,
                        episode = it.episode,
                        characters = it.characters,
                        url = it.url,
                        created = it.created
                    )
                }
            )

        }catch (exception: IOException){
            LoadResult.Error(exception)
        }
    }

}
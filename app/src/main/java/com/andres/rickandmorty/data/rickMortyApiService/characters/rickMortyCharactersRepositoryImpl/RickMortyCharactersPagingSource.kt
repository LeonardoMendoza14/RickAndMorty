package com.andres.rickandmorty.data.rickMortyApiService.characters.rickMortyCharactersRepositoryImpl

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.andres.rickandmorty.data.rickMortyApiService.RickMortyApiService
import com.andres.rickandmorty.domain.model.RickMortyCharactersModel
import java.io.IOException
import javax.inject.Inject

class RickMortyCharactersPagingSource @Inject constructor(val apiService: RickMortyApiService): PagingSource<Int, RickMortyCharactersModel>(){
    override fun getRefreshKey(state: PagingState<Int, RickMortyCharactersModel>): Int? {
        return state.anchorPosition
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, RickMortyCharactersModel> {
        Log.i("debug", "En clase RickMortyCharactersPagingSource")
        return try {
            val page = params.key ?: 1
            val response = apiService.getCharacters(page)
            val characters = response.body()?.results ?: emptyList()
            val nextPage = if (response.body()?.info?.next != null) page + 1 else null
            val prevPage = if (page > 1) page - 1 else null

            Log.i("debug", "datos preparados para retornarlos")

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

        } catch (exception: IOException) {
            Log.i("debug", "error en el paging")
            LoadResult.Error(exception)
        }
    }



}
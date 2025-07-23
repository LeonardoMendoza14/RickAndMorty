package com.andres.rickandmorty.domain.repository

import androidx.paging.PagingData
import com.andres.rickandmorty.domain.model.RickMortyCharactersModel
import kotlinx.coroutines.flow.Flow

interface RickMortyCharactersRepository {
    fun getCharacters(): Flow<PagingData<RickMortyCharactersModel>>

    fun getCharactersByQuery(query: String): Flow<PagingData<RickMortyCharactersModel>>
}
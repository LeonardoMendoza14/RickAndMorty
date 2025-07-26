package com.andres.rickandmorty.domain.repository

import com.andres.rickandmorty.data.local.dao.FavCharacterDao
import com.andres.rickandmorty.data.local.entities.FavCharacterEntity
import com.andres.rickandmorty.domain.model.RickMortyCharactersModel
import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel
import kotlinx.coroutines.flow.Flow

interface RickMortyFavCharacterLocalRepository {

    fun  getAllFavCharacters(): Flow<List<RickMortyCharactersModel>>

    suspend fun insertFavCharacter(favCharacter: RickMortyCharactersModel)

    suspend fun deleteFavCharacter(id: Int)

    suspend fun isCharacterInDatabase(id: Int): Boolean

}
package com.andres.rickandmorty.domain.repository

import com.andres.rickandmorty.domain.model.RickMortyCharacterModel

interface RickMortyCharacterRepository {
    suspend fun getCharacterById(id: Int): RickMortyCharacterModel?
    suspend fun getCharactersById(ids: String): List<RickMortyCharacterModel>
}
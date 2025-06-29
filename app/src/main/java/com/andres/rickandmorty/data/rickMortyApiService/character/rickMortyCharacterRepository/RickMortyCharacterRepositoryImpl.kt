package com.andres.rickandmorty.data.rickMortyApiService.character.rickMortyCharacterRepository

import com.andres.rickandmorty.data.rickMortyApiService.RickMortyApiService
import com.andres.rickandmorty.domain.model.RickMortyCharacterModel
import com.andres.rickandmorty.domain.repository.RickMortyCharacterRepository
import javax.inject.Inject

class RickMortyCharacterRepositoryImpl @Inject constructor(val apiService: RickMortyApiService):
    RickMortyCharacterRepository {

    override suspend fun getCharacterById(id: Int): RickMortyCharacterModel? {
        val character = apiService.getCharacterById(id).body()
        if(character != null){
            return RickMortyCharacterModel(
                id = character.id,
                name = character.name,
                status = character.status,
                species = character.species,
                type = character.type,
                gender = character.gender,
                origin = character.origin,
                location = character.location,
                image = character.image,
                episode = character.episode,
                url = character.url,
                created = character.created)
        } else{
            return null
        }
    }

    override suspend fun getCharactersById(ids: String): List<RickMortyCharacterModel> {
        val characters = apiService.getCharactersById(ids).body()
        return characters?.map { character ->
            RickMortyCharacterModel(
                id = character.id,
                name = character.name,
                status = character.status,
                species = character.species,
                type = character.type,
                gender = character.gender,
                origin = character.origin,
                location = character.location,
                image = character.image,
                episode = character.episode,
                url = character.url,
                created = character.created)
        } ?: emptyList()
    }
}
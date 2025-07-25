package com.andres.rickandmorty.data.local.repositoryImpl

import com.andres.rickandmorty.data.local.dao.FavCharacterDao
import com.andres.rickandmorty.data.local.entities.FavCharacterEntity
import com.andres.rickandmorty.domain.model.RickMortyCharactersModel
import com.andres.rickandmorty.domain.repository.RickMortyFavCharacterLocalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RickMortyFavCharacterLocalRepositoryImpl @Inject constructor(
    private val favCharacterDao: FavCharacterDao
) : RickMortyFavCharacterLocalRepository {

    override fun getAllFavCharacters(): Flow<List<RickMortyCharactersModel>> {
        val response = favCharacterDao.getAllFavCharacters()
        return response.map { character ->
            character.map { it ->
                RickMortyCharactersModel(
                    id = it.id,
                    name = it.name,
                    status = it.status,
                    gender = it.gender,
                    image = it.image,
                    url = it.url
                )
            }
        }
    }

    override suspend fun insertFavCharacter(favCharacter: RickMortyCharactersModel) {
        favCharacterDao.insertFavCharacter(
            FavCharacterEntity(
                id = favCharacter.id,
                name = favCharacter.name,
                status = favCharacter.status,
                gender = favCharacter.gender,
                image = favCharacter.image,
                url = favCharacter.url
            )
        )
    }

    override suspend fun deleteFavCharacter(id: Int) {
        favCharacterDao.deleteFavCharacter(id)
    }

    override suspend fun isCharacterInDatabase(id: Int): Boolean {
        return favCharacterDao.isCharacterInDatabase(id)
    }
}
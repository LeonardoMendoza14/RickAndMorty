package com.andres.rickandmorty.data.di

import com.andres.rickandmorty.data.rickMortyApiService.RickMortyApiService
import com.andres.rickandmorty.data.rickMortyApiService.character.rickMortyCharacterRepository.RickMortyCharacterRepositoryImpl
import com.andres.rickandmorty.data.rickMortyApiService.characters.rickMortyCharactersRepositoryImpl.RickMortyCharactersRepositoryImpl
import com.andres.rickandmorty.domain.repository.RickMortyCharacterRepository
import com.andres.rickandmorty.domain.repository.RickMortyCharactersRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    fun provideRickMortyCharactersRepository(apiService: RickMortyApiService): RickMortyCharactersRepository {
        return RickMortyCharactersRepositoryImpl(apiService)
    }

    @Provides
    fun provideRickMortyCharacterRepository(apiService: RickMortyApiService): RickMortyCharacterRepository {
        return RickMortyCharacterRepositoryImpl(apiService)

    }

}
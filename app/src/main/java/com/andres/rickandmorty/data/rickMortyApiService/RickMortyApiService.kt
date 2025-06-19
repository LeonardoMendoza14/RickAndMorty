package com.andres.rickandmorty.data.rickMortyApiService

import com.andres.rickandmorty.data.rickMortyApiService.character.rickMortyCharacterResponse.RickMortyCharacterResponseWrapper
import com.andres.rickandmorty.data.rickMortyApiService.characters.rickMortyCharactersResponse.RickMortyCharactersResponseWrapper
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickMortyApiService {

    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int): Response<RickMortyCharactersResponseWrapper>

    @GET("character/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): Response<RickMortyCharacterResponseWrapper>

}
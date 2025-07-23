package com.andres.rickandmorty.data.rickMortyApiService

import com.andres.rickandmorty.data.rickMortyApiService.character.rickMortyCharacterResponse.RickMortyCharacterResponseWrapper
import com.andres.rickandmorty.data.rickMortyApiService.characters.rickMortyCharactersResponse.RickMortyCharactersResponseWrapper
import com.andres.rickandmorty.data.rickMortyApiService.episode.rickMortyEpisodeResponse.RickMortyEpisodeResponseWrapper
import com.andres.rickandmorty.data.rickMortyApiService.episodes.rickMortyEpisodesResponse.RickMortyEpisodesByQueryResponseWrapper
import com.andres.rickandmorty.data.rickMortyApiService.episodes.rickMortyEpisodesResponse.RickMortyEpisodesResponseWrapper
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickMortyApiService {

    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int): Response<RickMortyCharactersResponseWrapper>

    @GET("character/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): Response<RickMortyCharacterResponseWrapper>

    @GET("character/{ids}")
    suspend fun getCharactersById(@Path("ids") ids: String): Response<List<RickMortyCharacterResponseWrapper>>

    @GET("character")
    suspend fun getCharactersByQuery(
        @Query("name") name: String,
        @Query("page") page: Int
    ): Response<RickMortyCharactersResponseWrapper>

    @GET("episode")
    suspend fun getEpisodes(@Query("page") page: Int): Response<RickMortyEpisodeResponseWrapper>

    @GET("episode/{ids}")
    suspend fun getEpisodesByIds(@Path("ids") ids: String): Response<List<RickMortyEpisodesResponseWrapper>>

    @GET("episode/{id}")
    suspend fun getEpisodeById(@Path("id") id: String): Response<RickMortyEpisodesResponseWrapper>

    @GET("episode")
    suspend fun getEpisodesByQuery(
        @Query("name") name: String,
        @Query("page") page: Int
    ): Response<RickMortyEpisodesByQueryResponseWrapper>

}
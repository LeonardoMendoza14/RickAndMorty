package com.andres.rickandmorty.data.di

import com.andres.rickandmorty.data.rickMortyApiService.RickMortyApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private val baseUrl: String = "https://rickandmortyapi.com/api/"

    @Singleton
    @Provides
    fun ProvideRickMortyApiService(retrofit: Retrofit):RickMortyApiService{
        return retrofit.create(RickMortyApiService::class.java)
    }

    @Singleton
    @Provides
    fun ProvideOkHttpClient():OkHttpClient{
        return OkHttpClient.Builder().build()
    }

    @Singleton
    @Provides
    fun ProvideRetrofit(okHttpClient: OkHttpClient):Retrofit{
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }



}
package com.andres.rickandmorty.data.di

import android.content.Context
import androidx.room.Room
import com.andres.rickandmorty.data.local.RickMortyDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocalModule {

    private const val DATABASE_NAME = "rickmorty_database"

    @Singleton
    @Provides
    fun provideFavCharacterDao(database: RickMortyDatabase) = database.getFavCharacterDao()

    @Singleton
    @Provides
    fun provideRoom(@ApplicationContext context: Context): RickMortyDatabase =
        Room.databaseBuilder(context, RickMortyDatabase::class.java, DATABASE_NAME).fallbackToDestructiveMigration().build()

    @Singleton
    @Provides
    fun profideFavEpisodeDao(database: RickMortyDatabase) = database.getFavEpisodeDao()

}
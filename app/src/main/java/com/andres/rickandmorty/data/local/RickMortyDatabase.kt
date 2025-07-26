package com.andres.rickandmorty.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.andres.rickandmorty.data.local.dao.FavCharacterDao
import com.andres.rickandmorty.data.local.dao.FavEpisodeDao
import com.andres.rickandmorty.data.local.entities.FavCharacterEntity
import com.andres.rickandmorty.data.local.entities.FavEpisodeEntity
import androidx.room.TypeConverters
import com.andres.rickandmorty.data.local.entities.converters.Converters

@Database(entities = [FavCharacterEntity::class, FavEpisodeEntity::class], version = 2)
@TypeConverters(Converters::class)
abstract class RickMortyDatabase: RoomDatabase() {

    abstract fun getFavCharacterDao(): FavCharacterDao

    abstract fun getFavEpisodeDao(): FavEpisodeDao

}
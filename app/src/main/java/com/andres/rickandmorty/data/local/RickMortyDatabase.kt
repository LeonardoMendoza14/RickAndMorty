package com.andres.rickandmorty.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.andres.rickandmorty.data.local.dao.FavCharacterDao
import com.andres.rickandmorty.data.local.entities.FavCharacterEntity

@Database(entities = [FavCharacterEntity::class], version = 1)
abstract class RickMortyDatabase: RoomDatabase() {

    abstract fun getFavCharacterDao(): FavCharacterDao

}
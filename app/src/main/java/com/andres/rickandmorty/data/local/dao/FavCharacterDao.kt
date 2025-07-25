package com.andres.rickandmorty.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.andres.rickandmorty.data.local.entities.FavCharacterEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavCharacterDao {

    @Query("SELECT * FROM favcharacter_table ORDER BY id ASC")
    fun getAllFavCharacters(): Flow<List<FavCharacterEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavCharacter(favCharacter: FavCharacterEntity)

    @Query("DELETE FROM favcharacter_table WHERE id = :id")
    suspend fun deleteFavCharacter(id: Int)

    @Query("SELECT EXISTS(SELECT 1 FROM favcharacter_table WHERE id = :id)")
    suspend fun isCharacterInDatabase(id: Int): Boolean

}
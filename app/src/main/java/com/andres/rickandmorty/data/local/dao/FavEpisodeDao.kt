package com.andres.rickandmorty.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.andres.rickandmorty.data.local.entities.FavCharacterEntity
import com.andres.rickandmorty.data.local.entities.FavEpisodeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavEpisodeDao {

    @Query("SELECT * FROM favepisode_entity ORDER BY id ASC")
    fun getAllFavEpisodes(): Flow<List<FavEpisodeEntity>>

    @Query("SELECT id FROM favepisode_entity")
    fun getAllFavoriteEpisodeIds(): Flow<List<Int>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavEpisode(favEpisode: FavEpisodeEntity)

    @Query("DELETE FROM favepisode_entity WHERE id = :id")
    suspend fun deleteFavEpisode(id: Int)

    @Query("SELECT EXISTS(SELECT 1 FROM favepisode_entity WHERE id = :id)")
    suspend fun isEpisodeInDatabase(id: Int): Boolean

}
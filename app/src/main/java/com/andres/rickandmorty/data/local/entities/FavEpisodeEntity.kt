package com.andres.rickandmorty.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favepisode_entity")
data class FavEpisodeEntity(
    @PrimaryKey
    @ColumnInfo(name = "id") val id: Int,
    @ColumnInfo(name = "name") val name: String,
    @ColumnInfo(name = "airDate") val airDate: String,
    @ColumnInfo(name = "characters") val characters: List<String>,
    @ColumnInfo(name = "episode") val episode: String,
    @ColumnInfo(name = "url") val url: String,
    @ColumnInfo(name = "created") val created: String
)
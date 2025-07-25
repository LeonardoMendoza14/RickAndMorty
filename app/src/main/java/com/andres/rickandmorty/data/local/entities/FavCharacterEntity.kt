package com.andres.rickandmorty.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favcharacter_table")
data class FavCharacterEntity(
    @PrimaryKey
    @ColumnInfo(name = "id") val id: Int,
    @ColumnInfo(name = "name") var name: String,
    @ColumnInfo(name = "status") var status: String,
    @ColumnInfo(name = "gender") var gender: String,
    @ColumnInfo(name = "image") var image: String,
    @ColumnInfo(name = "url") var url: String
)

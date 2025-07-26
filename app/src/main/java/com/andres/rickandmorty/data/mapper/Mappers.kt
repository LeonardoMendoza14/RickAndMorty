package com.andres.rickandmorty.data.mapper

import com.andres.rickandmorty.data.local.entities.FavEpisodeEntity
import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel

fun FavEpisodeEntity.toModel(): RickMortyEpisodeModel = RickMortyEpisodeModel(
    id = id,
    name = name,
    airDate = airDate,
    characters = characters,
    episode = episode,
    url = url,
    created = created
)

fun RickMortyEpisodeModel.toEntity(): FavEpisodeEntity = FavEpisodeEntity(
    id = id,
    name = name,
    airDate = airDate,
    characters = characters,
    episode = episode,
    url = url,
    created = created
)
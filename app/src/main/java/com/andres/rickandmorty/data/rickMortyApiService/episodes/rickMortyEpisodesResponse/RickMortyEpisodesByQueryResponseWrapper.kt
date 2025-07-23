package com.andres.rickandmorty.data.rickMortyApiService.episodes.rickMortyEpisodesResponse

import com.andres.rickandmorty.data.rickMortyApiService.episode.rickMortyEpisodeResponse.RickMortyEpisodeInfoResponse
import com.andres.rickandmorty.data.rickMortyApiService.episode.rickMortyEpisodeResponse.RickMortyEpisodeResultResponse
import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel
import com.google.gson.annotations.SerializedName

data class RickMortyEpisodesByQueryResponseWrapper(
    @SerializedName("info") val info : RickMortyEpisodeInfoResponse,
    @SerializedName("results") val results : List<RickMortyEpisodeResultResponse>
){
    fun toModel(): List<RickMortyEpisodeModel>{
        return results.map{
            RickMortyEpisodeModel(
                id = it.id,
                name = it.name,
                airDate = it.air_date,
                characters = it.characters,
                episode = it.episode,
                url = it.url,
                created = it.created
            )
        }
    }
}

package com.andres.rickandmorty.presentation.ui.episodesScreen.episodesViewModel

import androidx.compose.runtime.mutableStateMapOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andres.rickandmorty.domain.model.RickMortyCharacterModel
import com.andres.rickandmorty.domain.repository.RickMortyCharacterRepository
import com.andres.rickandmorty.domain.repository.RickMortyEpisodeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EpisodesViewModel @Inject constructor(
    episodesRepository: RickMortyEpisodeRepository,
    val characterRepository: RickMortyCharacterRepository
) : ViewModel(){
    val episodes = episodesRepository.getEpisodes()

    private val _charactersByEpisode = mutableStateMapOf<Int, List<RickMortyCharacterModel>>()
    val charactersByEpisode: Map<Int, List<RickMortyCharacterModel>> = _charactersByEpisode

    fun getCharacterList(episodeId: Int, characters: List<String>) {
        if (_charactersByEpisode.containsKey(episodeId)) return

        val ids = characters.map { it.substringAfterLast("/") }

        viewModelScope.launch{
            val characterList: List<RickMortyCharacterModel> = if (ids.size == 1) {
                characterRepository.getCharactersById(ids.first())
            } else {
                characterRepository.getCharactersById(ids = ids.joinToString(","))
            }

            _charactersByEpisode[episodeId] = (characterList)
        }
    }


}
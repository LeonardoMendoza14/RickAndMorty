package com.andres.rickandmorty.presentation.ui.episodesScreen.episodesViewModel

import androidx.compose.runtime.mutableStateMapOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andres.rickandmorty.domain.model.RickMortyCharacterModel
import com.andres.rickandmorty.domain.repository.RickMortyCharacterRepository
import com.andres.rickandmorty.domain.repository.RickMortyEpisodeRepository
import com.andres.rickandmorty.domain.repository.RickMortyEpisodesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EpisodesViewModel @Inject constructor(
    episodesRepository: RickMortyEpisodeRepository,
    queryRepository: RickMortyEpisodesRepository,
    val characterRepository: RickMortyCharacterRepository
) : ViewModel(){

    private val _query = MutableStateFlow("")
    val query = _query

    val episodes = _query
        .debounce(400)
        .distinctUntilChanged()
        .flatMapLatest {
            if(it.isBlank()){
                episodesRepository.getEpisodes()
            }else{
                queryRepository.getEpisodesByQuery(it)
            }
        }

    fun onQueryChange(query: String){
        _query.value = query
    }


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
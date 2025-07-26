package com.andres.rickandmorty.presentation.ui.favScreen.favScreenViewModel

import android.util.Log
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andres.rickandmorty.domain.model.RickMortyCharacterModel
import com.andres.rickandmorty.domain.model.RickMortyCharactersModel
import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel
import com.andres.rickandmorty.domain.repository.RickMortyCharacterRepository
import com.andres.rickandmorty.domain.repository.RickMortyFavCharacterLocalRepository
import com.andres.rickandmorty.domain.repository.RickMortyFavEpisodeLocalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavScreenViewModel @Inject constructor(
    private val dao: RickMortyFavCharacterLocalRepository,
    private val dao2: RickMortyFavEpisodeLocalRepository,
    private val characterRepository: RickMortyCharacterRepository
) : ViewModel() {

    private val _query = mutableStateOf(QueryType.CHARACTER)
    val query = _query

    fun setQueryType(newQuery: QueryType){
        Log.e("QUERY_TYPE", "Nuevo: $newQuery")
        _query.value = newQuery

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

    private val _characters = MutableStateFlow<List<RickMortyCharactersModel>>(emptyList())
    val characters = _characters

    val episodes: StateFlow<List<RickMortyEpisodeModel>> =
        dao2.getAllFavEpisodes()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

    init {
        viewModelScope.launch {
            dao.getAllFavCharacters().collect{ favList ->
                _characters.value = favList
            }
        }
    }

    fun deleteFavEpisode(id: Int){
        viewModelScope.launch {
            dao2.deleteFavEpisode(id)
        }

    }

}
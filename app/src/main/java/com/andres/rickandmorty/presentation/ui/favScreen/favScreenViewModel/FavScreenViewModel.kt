package com.andres.rickandmorty.presentation.ui.favScreen.favScreenViewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andres.rickandmorty.domain.model.RickMortyCharactersModel
import com.andres.rickandmorty.domain.repository.RickMortyFavCharacterLocalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavScreenViewModel @Inject constructor(
    private val dao: RickMortyFavCharacterLocalRepository
) : ViewModel() {

    private val _query = mutableStateOf(QueryType.CHARACTER)
    val query = _query

    fun setQueryType(newQuery: QueryType){
        _query.value = newQuery

    }

    private val _characters = MutableStateFlow<List<RickMortyCharactersModel>>(emptyList())
    val characters = _characters
    init {
        viewModelScope.launch {
            dao.getAllFavCharacters().collect{ favList ->
                _characters.value = favList
            }
        }
    }

}
package com.andres.rickandmorty.presentation.ui.characters_screen.charactersViewModel
import androidx.lifecycle.ViewModel
import com.andres.rickandmorty.domain.repository.RickMortyCharactersRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    charactersRepo: RickMortyCharactersRepository
) : ViewModel(){

    private val _query = MutableStateFlow("")
    val query = _query

    val characters = _query
        .debounce(400)
        .distinctUntilChanged()
        .flatMapLatest {
            if(it.isEmpty())
                charactersRepo.getCharacters()
            else {
                charactersRepo.getCharactersByQuery(it)
            }
        }


    fun setQuery(query: String){
        _query.value = query
    }


}
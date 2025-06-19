package com.andres.rickandmorty.presentation.ui.characters_screen.charactersViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andres.rickandmorty.domain.model.RickMortyCharacterModel
import com.andres.rickandmorty.domain.repository.RickMortyCharacterRepository
import com.andres.rickandmorty.domain.repository.RickMortyCharactersRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    val charactersRepo: RickMortyCharactersRepository,
    val characterRepo: RickMortyCharacterRepository
) : ViewModel(){
    val characters = charactersRepo.getCharacters()

    //private val _character = MutableStateFlow<RickMortyCharacterModel?>(null)
    //val character = _character.asStateFlow()

    //init {
    //    viewModelScope.launch {
    //        _character.value = characterRepo.getCharacterById(2)
    //    }
    //}

}
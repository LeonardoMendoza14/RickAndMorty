package com.andres.rickandmorty.presentation.ui.characters_screen.charactersViewModel
import androidx.lifecycle.ViewModel
import com.andres.rickandmorty.domain.repository.RickMortyCharactersRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    charactersRepo: RickMortyCharactersRepository
) : ViewModel(){
    val characters = charactersRepo.getCharacters()

}
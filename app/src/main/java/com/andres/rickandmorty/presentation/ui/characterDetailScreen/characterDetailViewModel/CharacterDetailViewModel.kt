package com.andres.rickandmorty.presentation.ui.characterDetailScreen.characterDetailViewModel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.util.fastJoinToString
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andres.rickandmorty.data.local.dao.FavCharacterDao
import com.andres.rickandmorty.data.local.entities.FavCharacterEntity
import com.andres.rickandmorty.domain.model.RickMortyCharacterModel
import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel
import com.andres.rickandmorty.domain.repository.RickMortyCharacterRepository
import com.andres.rickandmorty.domain.repository.RickMortyEpisodesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharacterDetailViewModel @Inject constructor(
    private val characterRepository: RickMortyCharacterRepository,
    private val episodeRepository: RickMortyEpisodesRepository,
    private val dao: FavCharacterDao
) : ViewModel(){

    var isFavourite = mutableStateOf(false)

    private var _characterDetail = mutableStateOf<RickMortyCharacterModel?>(null)
    val characterDetail: State<RickMortyCharacterModel?> = _characterDetail

    private val _episodes = mutableStateOf<List<RickMortyEpisodeModel>>(emptyList())
    val episodes: State<List<RickMortyEpisodeModel>> = _episodes

    fun getCharacterDetails(id: Int){
        viewModelScope.launch() {
            _characterDetail.value = characterRepository.getCharacterById(id)
            isFavourite.value = dao.isCharacterInDatabase(id)


            val ids = characterDetail.value?.episode?.mapNotNull {
                it.substringAfterLast("/")
            } ?: emptyList()

            if(ids.size == 1){
                val episode = episodeRepository.getEpisodeById(ids.first())
                _episodes.value = episode?.let { listOf(it) } ?: emptyList()
            }else if (ids.isNotEmpty()) {
                val episodeList = episodeRepository.getEpisodesById(ids = ids.joinToString(","))
                _episodes.value = episodeList ?: emptyList()
            }

        }
    }

    fun toggleFavourite(){
        viewModelScope.launch {
            if(isFavourite.value == false){
                dao.insertFavCharacter(
                    FavCharacterEntity(
                        id = characterDetail.value?.id ?: 0,
                        name = characterDetail.value?.name ?: "",
                        status = characterDetail.value?.status ?: "",
                        gender = characterDetail.value?.gender ?: "",
                        image = characterDetail.value?.image ?: "",
                        url = characterDetail.value?.url ?: ""
                    )
                )
                isFavourite.value = !isFavourite.value
            }else{
                dao.deleteFavCharacter(characterDetail.value?.id ?: 0)
                isFavourite.value = !isFavourite.value
            }
        }

    }

}
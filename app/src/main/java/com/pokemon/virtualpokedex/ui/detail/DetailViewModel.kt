package com.pokemon.virtualpokedex.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pokemon.virtualpokedex.data.model.PokemonDetail
import com.pokemon.virtualpokedex.data.repository.PokemonRepository
import com.pokemon.virtualpokedex.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: PokemonRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<PokemonDetail>>(UiState.Loading)
    val uiState: StateFlow<UiState<PokemonDetail>> = _uiState.asStateFlow()

    init {
        val pokemonId = savedStateHandle.get<Int>("pokemonId") ?: 1
        loadPokemonDetail(pokemonId)
    }

    private fun loadPokemonDetail(id: Int) {
        viewModelScope.launch {
            repository.getPokemonDetail(id).collect { state ->
                _uiState.value = state
            }
        }
    }
}

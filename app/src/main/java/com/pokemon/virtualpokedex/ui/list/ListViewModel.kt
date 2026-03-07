package com.pokemon.virtualpokedex.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pokemon.virtualpokedex.data.model.PokemonEntry
import com.pokemon.virtualpokedex.data.repository.PokemonRepository
import com.pokemon.virtualpokedex.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ListViewModel @Inject constructor(
    private val repository: PokemonRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<PokemonEntry>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<PokemonEntry>>> = _uiState.asStateFlow()

    init {
        loadPokemon()
    }

    fun loadPokemon() {
        viewModelScope.launch {
            repository.getPokemonList().collect { state ->
                _uiState.value = state
            }
        }
    }
}

package com.pokemon.virtualpokedex.data.repository

import com.pokemon.virtualpokedex.data.api.PokeApiService
import com.pokemon.virtualpokedex.data.model.PokemonDetail
import com.pokemon.virtualpokedex.data.model.PokemonEntry
import com.pokemon.virtualpokedex.ui.common.UiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PokemonRepository @Inject constructor(
    private val apiService: PokeApiService
) {

    /**
     * Fetches the original 150 Pokémon as a Flow of UiState.
     */
    fun getPokemonList(): Flow<UiState<List<PokemonEntry>>> = flow {
        emit(UiState.Loading)
        try {
            val response = apiService.getPokemonList(limit = 150, offset = 0)
            emit(UiState.Success(response.results))
        } catch (e: Exception) {
            emit(UiState.Error(e.message ?: "Failed to load Pokémon list"))
        }
    }

    /**
     * Fetches detailed information for a single Pokémon by ID.
     */
    fun getPokemonDetail(id: Int): Flow<UiState<PokemonDetail>> = flow {
        emit(UiState.Loading)
        try {
            val detail = apiService.getPokemonDetail(id)
            emit(UiState.Success(detail))
        } catch (e: Exception) {
            emit(UiState.Error(e.message ?: "Failed to load Pokémon details"))
        }
    }
}

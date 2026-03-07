package com.pokemon.virtualpokedex.ui.common

/**
 * Sealed interface representing the possible states of a UI operation.
 */
sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

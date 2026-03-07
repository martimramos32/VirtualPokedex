package com.pokemon.virtualpokedex.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Response from GET /api/v2/pokemon?limit=150
 */
@JsonClass(generateAdapter = true)
data class PokemonListResponse(
    @Json(name = "count") val count: Int,
    @Json(name = "results") val results: List<PokemonEntry>
)

/**
 * A single entry in the Pokémon list (name + resource URL).
 */
@JsonClass(generateAdapter = true)
data class PokemonEntry(
    @Json(name = "name") val name: String,
    @Json(name = "url") val url: String
) {
    /**
     * Extracts the Pokémon ID from its PokeAPI URL.
     * URL format: https://pokeapi.co/api/v2/pokemon/{id}/
     */
    val id: Int
        get() = url.trimEnd('/').substringAfterLast('/').toInt()

    /**
     * Official artwork URL derived from the Pokémon ID.
     */
    val imageUrl: String
        get() = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png"
}

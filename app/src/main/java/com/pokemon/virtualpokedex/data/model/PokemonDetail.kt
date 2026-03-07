package com.pokemon.virtualpokedex.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Response from GET /api/v2/pokemon/{id}
 */
@JsonClass(generateAdapter = true)
data class PokemonDetail(
    @Json(name = "id") val id: Int,
    @Json(name = "name") val name: String,
    @Json(name = "height") val height: Int,
    @Json(name = "weight") val weight: Int,
    @Json(name = "types") val types: List<TypeSlot>,
    @Json(name = "sprites") val sprites: Sprites
) {
    /** Height in metres (API returns decimetres). */
    val heightInMetres: Float get() = height / 10f

    /** Weight in kilograms (API returns hectograms). */
    val weightInKg: Float get() = weight / 10f

    /** Official artwork URL. */
    val imageUrl: String
        get() = sprites.other?.officialArtwork?.frontDefault
            ?: "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png"
}

@JsonClass(generateAdapter = true)
data class TypeSlot(
    @Json(name = "slot") val slot: Int,
    @Json(name = "type") val type: PokemonType
)

@JsonClass(generateAdapter = true)
data class PokemonType(
    @Json(name = "name") val name: String
)

@JsonClass(generateAdapter = true)
data class Sprites(
    @Json(name = "other") val other: OtherSprites?
)

@JsonClass(generateAdapter = true)
data class OtherSprites(
    @Json(name = "official-artwork") val officialArtwork: OfficialArtwork?
)

@JsonClass(generateAdapter = true)
data class OfficialArtwork(
    @Json(name = "front_default") val frontDefault: String?
)

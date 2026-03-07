package com.pokemon.virtualpokedex.data.api

import com.pokemon.virtualpokedex.data.model.PokemonDetail
import com.pokemon.virtualpokedex.data.model.PokemonListResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Retrofit service interface for the PokeAPI (https://pokeapi.co).
 */
interface PokeApiService {

    @GET("api/v2/pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int = 150,
        @Query("offset") offset: Int = 0
    ): PokemonListResponse

    @GET("api/v2/pokemon/{id}")
    suspend fun getPokemonDetail(
        @Path("id") id: Int
    ): PokemonDetail
}

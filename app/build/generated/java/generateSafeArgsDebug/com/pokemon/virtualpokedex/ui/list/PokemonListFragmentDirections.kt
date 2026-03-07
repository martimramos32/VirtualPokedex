package com.pokemon.virtualpokedex.ui.list

import android.os.Bundle
import androidx.`annotation`.CheckResult
import androidx.navigation.NavDirections
import com.pokemon.virtualpokedex.R
import kotlin.Int

public class PokemonListFragmentDirections private constructor() {
  private data class ActionPokemonListFragmentToPokemonDetailFragment(
    public val pokemonId: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_pokemonListFragment_to_pokemonDetailFragment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("pokemonId", this.pokemonId)
        return result
      }
  }

  public companion object {
    @CheckResult
    public fun actionPokemonListFragmentToPokemonDetailFragment(pokemonId: Int): NavDirections = ActionPokemonListFragmentToPokemonDetailFragment(pokemonId)
  }
}

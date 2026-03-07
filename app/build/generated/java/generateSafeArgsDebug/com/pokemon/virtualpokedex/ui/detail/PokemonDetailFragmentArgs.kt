package com.pokemon.virtualpokedex.ui.detail

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Int
import kotlin.jvm.JvmStatic

public data class PokemonDetailFragmentArgs(
  public val pokemonId: Int,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putInt("pokemonId", this.pokemonId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("pokemonId", this.pokemonId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): PokemonDetailFragmentArgs {
      bundle.setClassLoader(PokemonDetailFragmentArgs::class.java.classLoader)
      val __pokemonId : Int
      if (bundle.containsKey("pokemonId")) {
        __pokemonId = bundle.getInt("pokemonId")
      } else {
        throw IllegalArgumentException("Required argument \"pokemonId\" is missing and does not have an android:defaultValue")
      }
      return PokemonDetailFragmentArgs(__pokemonId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): PokemonDetailFragmentArgs {
      val __pokemonId : Int?
      if (savedStateHandle.contains("pokemonId")) {
        __pokemonId = savedStateHandle["pokemonId"]
        if (__pokemonId == null) {
          throw IllegalArgumentException("Argument \"pokemonId\" of type integer does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"pokemonId\" is missing and does not have an android:defaultValue")
      }
      return PokemonDetailFragmentArgs(__pokemonId)
    }
  }
}

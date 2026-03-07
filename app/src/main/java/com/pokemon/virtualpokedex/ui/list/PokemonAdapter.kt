package com.pokemon.virtualpokedex.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil3.load
import coil3.request.crossfade
import com.pokemon.virtualpokedex.R
import com.pokemon.virtualpokedex.data.model.PokemonEntry
import com.pokemon.virtualpokedex.databinding.ItemPokemonBinding
import java.util.Locale

class PokemonAdapter(
    private val onItemClick: (PokemonEntry) -> Unit
) : ListAdapter<PokemonEntry, PokemonAdapter.PokemonViewHolder>(PokemonDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PokemonViewHolder {
        val binding = ItemPokemonBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PokemonViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PokemonViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class PokemonViewHolder(
        private val binding: ItemPokemonBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(entry: PokemonEntry) {
            binding.pokemonName.text = entry.name.replaceFirstChar {
                if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString()
            }
            binding.pokemonNumber.text = String.format(Locale.getDefault(), "#%03d", entry.id)
            binding.pokemonImage.load(entry.imageUrl) {
                crossfade(true)
            }

            binding.root.setOnClickListener { onItemClick(entry) }
        }
    }

    private class PokemonDiffCallback : DiffUtil.ItemCallback<PokemonEntry>() {
        override fun areItemsTheSame(oldItem: PokemonEntry, newItem: PokemonEntry): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: PokemonEntry, newItem: PokemonEntry): Boolean =
            oldItem == newItem
    }
}

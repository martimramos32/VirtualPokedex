package com.pokemon.virtualpokedex.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import coil3.load
import coil3.request.crossfade
import com.google.android.material.chip.Chip
import com.pokemon.virtualpokedex.R
import com.pokemon.virtualpokedex.data.model.PokemonDetail
import com.pokemon.virtualpokedex.databinding.FragmentPokemonDetailBinding
import com.pokemon.virtualpokedex.ui.common.UiState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.util.Locale

@AndroidEntryPoint
class PokemonDetailFragment : Fragment() {

    private var _binding: FragmentPokemonDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DetailViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPokemonDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupToolbar()
        observeState()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is UiState.Loading -> showLoading()
                        is UiState.Success -> showDetail(state.data)
                        is UiState.Error -> showError(state.message)
                    }
                }
            }
        }
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.detailContent.visibility = View.GONE
        binding.errorLayout.visibility = View.GONE
    }

    private fun showDetail(detail: PokemonDetail) {
        binding.progressBar.visibility = View.GONE
        binding.detailContent.visibility = View.VISIBLE
        binding.errorLayout.visibility = View.GONE

        val displayName = detail.name.replaceFirstChar {
            if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString()
        }

        binding.toolbar.title = displayName
        binding.pokemonName.text = displayName
        binding.pokemonNumber.text = String.format(Locale.getDefault(), "#%03d", detail.id)
        binding.pokemonHeight.text = String.format(Locale.getDefault(), "%.1f m", detail.heightInMetres)
        binding.pokemonWeight.text = String.format(Locale.getDefault(), "%.1f kg", detail.weightInKg)

        binding.pokemonImage.load(detail.imageUrl) {
            crossfade(true)
        }

        // Populate type chips
        binding.typesChipGroup.removeAllViews()
        detail.types.forEach { typeSlot ->
            val chip = Chip(requireContext()).apply {
                text = typeSlot.type.name.replaceFirstChar {
                    if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString()
                }
                isClickable = false
                isCheckable = false
                setChipBackgroundColorResource(getTypeColor(typeSlot.type.name))
                setTextColor(resources.getColor(android.R.color.white, null))
            }
            binding.typesChipGroup.addView(chip)
        }
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.detailContent.visibility = View.GONE
        binding.errorLayout.visibility = View.VISIBLE
        binding.errorMessage.text = message
    }

    /**
     * Returns a color resource ID for the given Pokémon type name.
     */
    private fun getTypeColor(typeName: String): Int {
        return when (typeName.lowercase()) {
            "fire" -> R.color.type_fire
            "water" -> R.color.type_water
            "grass" -> R.color.type_grass
            "electric" -> R.color.type_electric
            "ice" -> R.color.type_ice
            "fighting" -> R.color.type_fighting
            "poison" -> R.color.type_poison
            "ground" -> R.color.type_ground
            "flying" -> R.color.type_flying
            "psychic" -> R.color.type_psychic
            "bug" -> R.color.type_bug
            "rock" -> R.color.type_rock
            "ghost" -> R.color.type_ghost
            "dragon" -> R.color.type_dragon
            "normal" -> R.color.type_normal
            "fairy" -> R.color.type_fairy
            else -> R.color.type_normal
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

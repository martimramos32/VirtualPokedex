package com.pokemon.virtualpokedex.ui.list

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
import androidx.recyclerview.widget.GridLayoutManager
import com.pokemon.virtualpokedex.databinding.FragmentPokemonListBinding
import com.pokemon.virtualpokedex.ui.common.UiState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class PokemonListFragment : Fragment() {

    private var _binding: FragmentPokemonListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ListViewModel by viewModels()

    private lateinit var adapter: PokemonAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPokemonListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeState()
        setupRetryButton()
    }

    private fun setupRecyclerView() {
        adapter = PokemonAdapter { entry ->
            val action = PokemonListFragmentDirections
                .actionPokemonListFragmentToPokemonDetailFragment(entry.id)
            findNavController().navigate(action)
        }
        binding.pokemonRecyclerView.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = this@PokemonListFragment.adapter
            setHasFixedSize(true)
        }
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is UiState.Loading -> showLoading()
                        is UiState.Success -> showPokemonList(state.data)
                        is UiState.Error -> showError(state.message)
                    }
                }
            }
        }
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.pokemonRecyclerView.visibility = View.GONE
        binding.errorLayout.visibility = View.GONE
    }

    private fun showPokemonList(data: List<com.pokemon.virtualpokedex.data.model.PokemonEntry>) {
        binding.progressBar.visibility = View.GONE
        binding.pokemonRecyclerView.visibility = View.VISIBLE
        binding.errorLayout.visibility = View.GONE
        adapter.submitList(data)
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.pokemonRecyclerView.visibility = View.GONE
        binding.errorLayout.visibility = View.VISIBLE
        binding.errorMessage.text = message
    }

    private fun setupRetryButton() {
        binding.retryButton.setOnClickListener {
            viewModel.loadPokemon()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

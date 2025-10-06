@file:OptIn(ExperimentalCoroutinesApi::class)

package com.example.pokedex.ui.screens.home

import androidx.compose.runtime.Stable
import androidx.lifecycle.viewModelScope
import com.example.pokedex.model.Pokemon
import com.example.pokedex.repository.PokedexRepository
import com.example.pokedex.ui.base.BaseViewModel
import com.example.pokedex.ui.base.ViewModelStateFlow
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val pokedexRepository: PokedexRepository,
) : BaseViewModel() {

    internal val uiState: ViewModelStateFlow<HomeUiState> = viewModelStateFlow(HomeUiState.Loading)
    private var isLastPageReached = false

    private val pokemonFetchingIndex: MutableStateFlow<Int> = MutableStateFlow(0)
    val pokemonList: StateFlow<List<Pokemon>> = pokemonFetchingIndex.flatMapLatest { page ->
        pokedexRepository.fetchPokemonList(
            page = page,
            onStart = { uiState.tryEmit(key, HomeUiState.Loading) },
            onComplete = { uiState.tryEmit(key, HomeUiState.Idle) },
            onLastPageReached = { isLastPageReached = true },
            onError = { uiState.tryEmit(key, HomeUiState.Error(it)) },
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList(),
    )

    fun fetchNextPokemonList() {
        if (uiState.value != HomeUiState.Loading && !isLastPageReached) {
            pokemonFetchingIndex.value++
        }
    }
}

@Stable
internal sealed interface HomeUiState {

    data object Idle : HomeUiState

    data object Loading : HomeUiState

    data class Error(val message: String?) : HomeUiState
}
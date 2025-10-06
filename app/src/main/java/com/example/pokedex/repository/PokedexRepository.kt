package com.example.pokedex.repository

import androidx.annotation.WorkerThread
import com.example.pokedex.model.Pokemon
import com.example.pokedex.model.PokemonInfo
import kotlinx.coroutines.flow.Flow

interface PokedexRepository {

    @WorkerThread
    fun fetchPokemonList(
        page: Int,
        onStart: () -> Unit,
        onComplete: () -> Unit,
        onLastPageReached: () -> Unit,
        onError: (String?) -> Unit,
    ): Flow<List<Pokemon>>

    @WorkerThread
    fun fetchPokemonInfo(
        name: String,
        onComplete: () -> Unit,
        onError: (String?) -> Unit,
    ): Flow<PokemonInfo>
}
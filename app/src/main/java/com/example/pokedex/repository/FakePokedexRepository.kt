package com.example.pokedex.repository

import com.example.pokedex.model.Pokemon
import com.example.pokedex.model.PokemonInfo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class FakePokedexRepository : PokedexRepository {
    override fun fetchPokemonList(
        page: Int,
        onStart: () -> Unit,
        onComplete: () -> Unit,
        onLastPageReached: () -> Unit,
        onError: (String?) -> Unit,
    ): Flow<List<Pokemon>> = flowOf()

    override fun fetchPokemonInfo(
        name: String,
        onComplete: () -> Unit,
        onError: (String?) -> Unit,
    ): Flow<PokemonInfo> = flowOf()
}
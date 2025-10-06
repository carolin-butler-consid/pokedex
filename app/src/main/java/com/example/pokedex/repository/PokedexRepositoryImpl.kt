package com.example.pokedex.repository

import androidx.annotation.WorkerThread
import com.example.pokedex.database.PokemonDao
import com.example.pokedex.database.PokemonInfoDao
import com.example.pokedex.database.entity.mapper.ErrorResponseMapper
import com.example.pokedex.database.entity.mapper.asDomain
import com.example.pokedex.database.entity.mapper.asEntity
import com.example.pokedex.service.PokedexClient
import com.skydoves.sandwich.ApiResponse
import com.skydoves.sandwich.map
import com.skydoves.sandwich.message
import com.skydoves.sandwich.onError
import com.skydoves.sandwich.onException
import com.skydoves.sandwich.onFailure
import com.skydoves.sandwich.suspendOnSuccess
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onStart
import javax.inject.Inject

class PokedexRepositoryImpl @Inject constructor(
    private val pokedexClient: PokedexClient,
    private val pokemonDao: PokemonDao,
    private val pokemonInfoDao: PokemonInfoDao
) : PokedexRepository {

    @WorkerThread
    override fun fetchPokemonList(
        page: Int,
        onStart: () -> Unit,
        onComplete: () -> Unit,
        onLastPageReached: () -> Unit,
        onError: (String?) -> Unit,
    ) = flow {
        var pokemons = pokemonDao.getPokemonList(page).asDomain()
        if (pokemons.isEmpty()) {
            /**
             * fetches a list of [Pokemon] from the network and getting [ApiResponse] asynchronously.
             * @see [suspendOnSuccess](https://github.com/skydoves/sandwich#apiresponse-extensions-for-coroutines)
             */
            val response = pokedexClient.fetchPokemonList(page = page)
            response.suspendOnSuccess {
                if (data.next == null) {
                    onLastPageReached()
                }

                pokemons = data.results
                pokemons.forEach { pokemon -> pokemon.page = page }
                pokemonDao.insertPokemonList(pokemons.asEntity())
                emit(pokemonDao.getAllPokemonList(page).asDomain())
            }.onFailure { // handles the all error cases from the API request fails.
                onError(message())
            }
        } else {
            emit(pokemonDao.getAllPokemonList(page).asDomain())
        }
    }.onStart { onStart() }.onCompletion { onComplete() }.flowOn(Dispatchers.IO)

    @WorkerThread
    override fun fetchPokemonInfo(
        name: String,
        onComplete: () -> Unit,
        onError: (String?) -> Unit
    ) =
        flow {
            val pokemonInfo = pokemonInfoDao.getPokemonInfo(name)
            if (pokemonInfo == null) {
                /**
                 * fetches a [PokemonInfo] from the network and getting [ApiResponse] asynchronously.
                 * @see [suspendOnSuccess](https://github.com/skydoves/sandwich#apiresponse-extensions-for-coroutines)
                 */
                val response = pokedexClient.fetchPokemonInfo(name = name)
                response.suspendOnSuccess {
                    pokemonInfoDao.insertPokemonInfo(data.asEntity())
                    emit(data)
                }
                    // handles the case when the API request gets an error response.
                    // e.g., internal server error.
                    .onError {
                        /** maps the [ApiResponse.Failure.Error] to the [PokemonErrorResponse] using the mapper. */
                        map(ErrorResponseMapper) { onError("[Code: $code]: $message") }
                    }
                    // handles the case when the API request gets an exception response.
                    // e.g., network connection error.
                    .onException { onError(message) }
            } else {
                emit(pokemonInfo.asDomain())
            }
        }.onCompletion { onComplete() }.flowOn(Dispatchers.IO)
}
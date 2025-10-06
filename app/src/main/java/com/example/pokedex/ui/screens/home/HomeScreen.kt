@file:OptIn(ExperimentalCoroutinesApi::class)

package com.example.pokedex.ui.screens.home

import android.annotation.SuppressLint
import android.content.res.Configuration
import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.pokedex.R
import com.example.pokedex.model.Pokemon
import com.example.pokedex.repository.FakePokedexRepository
import com.example.pokedex.ui.component.PokedexAppBar
import com.example.pokedex.ui.component.PokedexCircularProgress
import com.example.pokedex.ui.preview.PreviewUtils
import com.example.pokedex.ui.screens.Screen
import com.example.pokedex.ui.theme.PokedexTheme
import com.kmpalette.palette.graphics.Palette
import com.skydoves.landscapist.ImageOptions
import com.skydoves.landscapist.components.rememberImageComponent
import com.skydoves.landscapist.glide.GlideImage
import com.skydoves.landscapist.palette.PalettePlugin
import com.skydoves.landscapist.palette.rememberPaletteState
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.ExperimentalCoroutinesApi

@Composable
fun HomeScreen(navController: NavController, homeViewModel: HomeViewModel = hiltViewModel()) {

    val uiState by homeViewModel.uiState.collectAsStateWithLifecycle()
    val pokemonList by homeViewModel.pokemonList.collectAsStateWithLifecycle()

    Column(modifier = Modifier.fillMaxSize()) {
        PokedexAppBar()

        HomeContent(
            navController = navController,
            uiState = uiState,
            pokemonList = pokemonList.toImmutableList(),
            fetchNextPokemonList = homeViewModel::fetchNextPokemonList,
        )
    }
}

@Composable
private fun HomeContent(
    navController: NavController,
    uiState: HomeUiState,
    pokemonList: ImmutableList<Pokemon>,
    fetchNextPokemonList: () -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        val threadHold = 8
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(6.dp),
        ) {
            itemsIndexed(
                items = pokemonList,
                key = { _, pokemon -> pokemon.name }) { index, pokemon ->
                if ((index + threadHold) >= pokemonList.size && uiState != HomeUiState.Loading) {
                    fetchNextPokemonList()
                }

                var palette by rememberPaletteState()
                val backgroundColor by palette.paletteBackgroundColor()

                PokemonCard(
                    navController = navController,
                    pokemon = pokemon,
                    onPaletteLoaded = { palette = it },
                    backgroundColor = backgroundColor
                )
            }
        }

        if (uiState == HomeUiState.Loading) {
            PokedexCircularProgress()
        }
    }
}

@Composable
private fun PokemonCard(
    navController: NavController,
    onPaletteLoaded: (Palette) -> Unit,
    backgroundColor: Color,
    pokemon: Pokemon,
) {
    Card(
        modifier = Modifier
            .padding(6.dp)
            .fillMaxWidth()
            .clickable {
                navController.navigate(route = Screen.Detail.route + "?pokemon=${pokemon.name}")
            },
        shape = RoundedCornerShape(14.dp),
        colors = CardColors(
            containerColor = backgroundColor,
            contentColor = backgroundColor,
            disabledContainerColor = backgroundColor,
            disabledContentColor = backgroundColor,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        GlideImage(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 20.dp)
                .size(120.dp),
            imageModel = { pokemon.imageUrl },
            imageOptions = ImageOptions(contentScale = ContentScale.Inside),
            component = rememberImageComponent {

                if (!LocalInspectionMode.current) {
                    +PalettePlugin(
                        imageModel = pokemon.imageUrl,
                        useCache = true,
                        paletteLoadedListener = { onPaletteLoaded.invoke(it) },
                    )
                }
            },
            previewPlaceholder = painterResource(
                id = R.drawable.pokemon_preview,
            ),
        )
        Text(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .fillMaxWidth()
                .padding(12.dp),
            text = pokemon.name,
            color = PokedexTheme.colors.black,
            textAlign = TextAlign.Center,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
        )
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun PokedexHomePreview() {
    val navController = rememberNavController()
    PokedexTheme {
        HomeScreen(
            navController = navController,
            homeViewModel = HomeViewModel(pokedexRepository = FakePokedexRepository()),
        )
    }
}

@Preview
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun HomeContentPreview() {
    val navController = rememberNavController()
    PokedexTheme {
        HomeContent(
            navController = navController,
            uiState = HomeUiState.Idle,
            pokemonList = PreviewUtils.mockPokemonList().toImmutableList(),
            fetchNextPokemonList = { HomeViewModel(pokedexRepository = FakePokedexRepository()) },
        )
    }
}


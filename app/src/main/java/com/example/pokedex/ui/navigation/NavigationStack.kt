package com.example.pokedex.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pokedex.ui.screens.Screen
import com.example.pokedex.ui.screens.detail.DetailScreen
import com.example.pokedex.ui.screens.home.HomeScreen

@Composable
fun NavigationStack() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(route = Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(
            route = Screen.Detail.route + "?pokemon={pokemon}",
            arguments = listOf(
                navArgument("pokemon") {
                    type = NavType.StringType
                    nullable = true
                }
            )
        ) {
            DetailScreen(pokemonName = it.arguments?.getString("pokemon"))
        }
    }
}
package com.example.cocktailapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.cocktailapp.ui.screens.detail.DetailScreen
import com.example.cocktailapp.ui.screens.detail.DetailViewModel
import com.example.cocktailapp.ui.screens.favorites.FavoritesScreen
import com.example.cocktailapp.ui.screens.favorites.FavoritesViewModel
import com.example.cocktailapp.ui.screens.search.SearchScreen
import com.example.cocktailapp.ui.screens.search.SearchViewModel

@Composable
fun AppNavHost(
    searchViewModel: SearchViewModel,
    favoritesViewModel: FavoritesViewModel,
    detailViewModelFactory: (String) -> DetailViewModel
) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "search") {
        composable("search") {
            SearchScreen(
                searchViewModel,
                onCocktailClick = { id -> navController.navigate("detail/$id") },
                onFavoritesClick = { navController.navigate("favorites") }
            )
        }
        composable(
            route = "detail/{cocktailId}",
            arguments = listOf(navArgument("cocktailId") { type = NavType.StringType })
        ) { entry ->
            val id = entry.arguments?.getString("cocktailId") ?: ""
            DetailScreen(detailViewModelFactory(id)) { navController.popBackStack() }
        }
        composable("favorites") {
            FavoritesScreen(
                favoritesViewModel,
                onCocktailClick = { id -> navController.navigate("detail/$id") },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
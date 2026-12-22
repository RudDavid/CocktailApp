package com.example.cocktailapp.ui.screens.favorites

import com.example.cocktailapp.data.db.CocktailEntity

data class FavoritesUiState(
    val favorites: List<CocktailEntity> = emptyList(),
    val isEmpty: Boolean = true
)
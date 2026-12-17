package com.example.cocktailapp.ui.screens.detail

import com.example.cocktailapp.data.model.Cocktail

data class DetailUiState(
    val isLoading: Boolean = true,
    val cocktail: Cocktail? = null,
    val isFavorite: Boolean = false,
    val error: String? = null
)
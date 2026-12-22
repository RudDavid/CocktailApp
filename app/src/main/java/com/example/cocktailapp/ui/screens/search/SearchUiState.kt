package com.example.cocktailapp.ui.screens.search

import com.example.cocktailapp.data.model.Cocktail

data class SearchUiState(
    val query: String = "",
    val isLoading: Boolean = false,
    val cocktails: List<Cocktail> = emptyList(),
    val error: String? = null,
    val isEmpty: Boolean = false
)
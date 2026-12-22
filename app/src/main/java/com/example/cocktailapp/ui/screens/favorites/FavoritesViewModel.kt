package com.example.cocktailapp.ui.screens.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cocktailapp.data.repository.CocktailRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class FavoritesViewModel(private val repo: CocktailRepository) : ViewModel() {
    val state: StateFlow<FavoritesUiState> = repo.favorites()
        .map { FavoritesUiState(favorites = it, isEmpty = it.isEmpty()) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), FavoritesUiState())
}
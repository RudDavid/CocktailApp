package com.example.cocktailapp.ui.screens.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cocktailapp.data.repository.CocktailRepository
import com.example.cocktailapp.domain.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface DetailEvent {
    object Load : DetailEvent
    object ToggleFavorite : DetailEvent
}

class DetailViewModel(
    private val repo: CocktailRepository,
    private val id: String
) : ViewModel() {

    private val _state = MutableStateFlow(DetailUiState())
    val state: StateFlow<DetailUiState> = _state.asStateFlow()

    init { onEvent(DetailEvent.Load) }

    fun onEvent(event: DetailEvent) {
        when (event) {
            DetailEvent.Load -> viewModelScope.launch {
                _state.update { it.copy(isLoading = true, error = null) }
                when (val res = repo.detail(id)) {
                    is Result.Success -> _state.update {
                        it.copy(isLoading = false, cocktail = res.data, isFavorite = repo.isFavorite(id))
                    }
                    is Result.Error -> _state.update { it.copy(isLoading = false, error = res.message) }
                    Result.Loading -> Unit
                }
            }
            DetailEvent.ToggleFavorite -> viewModelScope.launch {
                _state.value.cocktail?.let {
                    repo.toggleFavorite(it)
                    _state.update { s -> s.copy(isFavorite = !s.isFavorite) }
                }
            }
        }
    }
}
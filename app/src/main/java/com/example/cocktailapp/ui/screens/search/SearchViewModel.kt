package com.example.cocktailapp.ui.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cocktailapp.data.repository.CocktailRepository
import com.example.cocktailapp.domain.Result
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed interface SearchEvent {
    data class QueryChanged(val value: String) : SearchEvent
    object Retry : SearchEvent
}

@OptIn(FlowPreview::class)
class SearchViewModel(
    private val repo: CocktailRepository
) : ViewModel() {

    private val _state = MutableStateFlow(SearchUiState())
    val state: StateFlow<SearchUiState> = _state.asStateFlow()

    private val queryFlow = MutableStateFlow("")

    init {
        viewModelScope.launch {
            queryFlow
                .debounce(300)
                .distinctUntilChanged()
                .flatMapLatest { q ->
                    if (q.length < 2) flowOf(Result.Success(emptyList()))
                    else repo.search(q)
                }
                .collect { result ->
                    _state.update { s ->
                        when (result) {
                            is Result.Loading -> s.copy(isLoading = true, error = null)
                            is Result.Success -> s.copy(
                                isLoading = false,
                                cocktails = result.data,
                                isEmpty = result.data.isEmpty(),
                                error = null
                            )
                            is Result.Error -> s.copy(
                                isLoading = false,
                                error = result.message,
                                isEmpty = false
                            )
                        }
                    }
                }
        }
    }

    fun onEvent(event: SearchEvent) {
        when (event) {
            is SearchEvent.QueryChanged -> {
                _state.update { it.copy(query = event.value, isLoading = event.value.length >= 2) }
                queryFlow.value = event.value
            }
            SearchEvent.Retry -> queryFlow.value = _state.value.query
        }
    }
}
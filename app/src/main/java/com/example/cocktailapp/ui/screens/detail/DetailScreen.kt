package com.example.cocktailapp.ui.screens.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.cocktailapp.ui.components.ErrorBox
import com.example.cocktailapp.ui.components.LoadingBox
import androidx.compose.ui.res.stringResource
import com.example.cocktailapp.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(viewModel: DetailViewModel, onBack: () -> Unit) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(state.cocktail?.name ?: "Детали") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    if (state.cocktail != null) {
                        IconButton(onClick = { viewModel.onEvent(DetailEvent.ToggleFavorite) }) {
                            Icon(
                                if (state.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "В избранное"
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        when {
            state.isLoading -> LoadingBox()
            state.error != null -> ErrorBox(state.error!!) { viewModel.onEvent(DetailEvent.Load) }
            state.cocktail != null -> {
                val c = state.cocktail!!
                Column(
                    Modifier.padding(padding).padding(16.dp).verticalScroll(rememberScrollState())
                ) {
                    AsyncImage(
                        model = c.thumbnail,
                        contentDescription = c.name,
                        modifier = Modifier.fillMaxWidth().height(200.dp)
                    )
                    Spacer(Modifier.height(16.dp))
                    Text(c.name, style = MaterialTheme.typography.headlineMedium)
                    c.category?.let { Text("Категория: $it") }
                    c.alcoholic?.let { Text("Алкоголь: $it") }
                    c.glass?.let { Text("Бокал: $it") }
                    Spacer(Modifier.height(12.dp))
                    Text(stringResource(R.string.ingredients), style = MaterialTheme.typography.titleMedium)
                    c.ingredients().forEach { (ing, m) -> Text("• $ing $m") }
                    Spacer(Modifier.height(12.dp))
                    Text(stringResource(R.string.instructions), style = MaterialTheme.typography.titleMedium)
                    Text(c.instructions ?: stringResource(R.string.no_instructions))
                }
            }
        }
    }
}
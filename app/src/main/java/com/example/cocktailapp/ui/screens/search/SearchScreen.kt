package com.example.cocktailapp.ui.screens.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.cocktailapp.data.model.Cocktail
import com.example.cocktailapp.ui.components.ErrorBox
import com.example.cocktailapp.ui.components.InfoBox
import com.example.cocktailapp.ui.components.LoadingBox
import com.example.cocktailapp.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    onCocktailClick: (String) -> Unit,
    onFavoritesClick: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var query by rememberSaveable { mutableStateOf("") }

    LaunchedEffect(Unit) {
        if (query.isNotEmpty() && state.query != query) {
            viewModel.onEvent(SearchEvent.QueryChanged(query))
        }
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.app_name)) },
                actions = {
                    IconButton(onClick = onFavoritesClick) {
                        Icon(Icons.Default.Favorite, contentDescription = "Избранное")
                    }
                }
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = {
                    query = it
                    viewModel.onEvent(SearchEvent.QueryChanged(it))
                },
                label = { Text(stringResource(R.string.search_hint)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(12.dp))
            when {
                state.isLoading -> LoadingBox()
                state.error != null -> ErrorBox(state.error!!) { viewModel.onEvent(SearchEvent.Retry) }
                state.query.length < 2 -> InfoBox(stringResource(R.string.enter_min_2))
                state.isEmpty -> InfoBox(stringResource(R.string.nothing_found))
                else -> LazyColumn {
                    items(state.cocktails, key = { it.id }) { cocktail ->
                        CocktailCard(cocktail) { onCocktailClick(cocktail.id) }
                    }
                }
            }
        }
    }
}

@Composable
fun CocktailCard(cocktail: Cocktail, onClick: () -> Unit) {
    Card(
        Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = cocktail.thumbnail,
                contentDescription = cocktail.name,
                modifier = Modifier.size(64.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(cocktail.name, style = MaterialTheme.typography.titleMedium)
                cocktail.category?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
            }
        }
    }
}
package com.example.cocktailapp.ui.screens.favorites

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.cocktailapp.ui.components.InfoBox
import androidx.compose.ui.res.stringResource
import com.example.cocktailapp.R

@Composable
fun FavoritesScreen(viewModel: FavoritesViewModel, onCocktailClick: (String) -> Unit) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    if (state.isEmpty) {
        InfoBox(stringResource(R.string.favorites_empty))
    } else {
        LazyColumn(Modifier.padding(16.dp)) {
            items(state.favorites, key = { it.id }) { e ->
                Card(
                    Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { onCocktailClick(e.id) },
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(
                            model = e.thumbnail,
                            contentDescription = e.name,
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(e.name, style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }
    }
}
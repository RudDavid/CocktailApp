package com.example.cocktailapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.cocktailapp.data.api.CocktailApi
import com.example.cocktailapp.data.db.AppDatabase
import com.example.cocktailapp.data.repository.CocktailRepository
import com.example.cocktailapp.ui.navigation.AppNavHost
import com.example.cocktailapp.ui.screens.detail.DetailViewModel
import com.example.cocktailapp.ui.screens.favorites.FavoritesViewModel
import com.example.cocktailapp.ui.screens.search.SearchViewModel
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val api = Retrofit.Builder()
            .baseUrl("https://www.thecocktaildb.com/api/json/v1/1/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CocktailApi::class.java)

        val db = AppDatabase.get(this)
        val repo = CocktailRepository(api, db.dao())

        setContent {
            val searchVm: SearchViewModel = viewModel(
                factory = viewModelFactory {
                    initializer { SearchViewModel(repo) }
                }
            )
            val favVm: FavoritesViewModel = viewModel(
                factory = viewModelFactory {
                    initializer { FavoritesViewModel(repo) }
                }
            )

            AppNavHost(
                searchViewModel = searchVm,
                favoritesViewModel = favVm,
                detailViewModelFactory = { id -> DetailViewModel(repo, id) }
            )
        }
    }
}
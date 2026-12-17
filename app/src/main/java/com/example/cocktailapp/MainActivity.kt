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

        val searchVm = SearchViewModel(repo)
        val favVm = FavoritesViewModel(repo)

        setContent {
            AppNavHost(
                searchViewModel = searchVm,
                favoritesViewModel = favVm,
                detailViewModelFactory = { id -> DetailViewModel(repo, id) }
            )
        }
    }
}
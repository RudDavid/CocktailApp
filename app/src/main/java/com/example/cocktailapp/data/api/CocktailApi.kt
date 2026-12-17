package com.example.cocktailapp.data.api

import com.example.cocktailapp.data.model.CocktailResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface CocktailApi {
    @GET("search.php")
    suspend fun searchCocktails(@Query("s") name: String): CocktailResponse

    @GET("lookup.php")
    suspend fun lookupCocktail(@Query("i") id: String): CocktailResponse
}
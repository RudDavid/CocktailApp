package com.example.cocktailapp.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cocktails")
data class CocktailEntity(
    @PrimaryKey val id: String,
    val name: String,
    val thumbnail: String?,
    val instructions: String?,
    val category: String?,
    val alcoholic: String?,
    val glass: String?,
    val ingredientsJson: String,
    val isFavorite: Boolean = false,
    val cachedAt: Long = System.currentTimeMillis()
)
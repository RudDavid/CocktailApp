package com.example.cocktailapp.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CocktailDao {
    @Query("SELECT * FROM cocktails WHERE isFavorite = 1 ORDER BY name")
    fun favorites(): Flow<List<CocktailEntity>>

    @Query("SELECT * FROM cocktails WHERE id = :id")
    suspend fun byId(id: String): CocktailEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: CocktailEntity)

    @Query("UPDATE cocktails SET isFavorite = :fav WHERE id = :id")
    suspend fun setFavorite(id: String, fav: Boolean)

    @Query("SELECT * FROM cocktails WHERE name LIKE '%' || :q || '%' ORDER BY name")
    suspend fun searchCached(q: String): List<CocktailEntity>
}
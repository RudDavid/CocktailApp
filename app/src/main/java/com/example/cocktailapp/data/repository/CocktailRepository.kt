package com.example.cocktailapp.data.repository

import com.example.cocktailapp.data.api.CocktailApi
import com.example.cocktailapp.data.db.CocktailDao
import com.example.cocktailapp.data.db.CocktailEntity
import com.example.cocktailapp.data.model.Cocktail
import com.example.cocktailapp.domain.Result
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext

class CocktailRepository(
    private val api: CocktailApi,
    private val dao: CocktailDao
) {
    private val gson = Gson()

    // "Сначала кэш, потом сеть": отдаём кэш, затем обновляем из сети
    fun search(query: String): Flow<Result<List<Cocktail>>> = flow {
        val cached = dao.searchCached(query).map { it.toCocktail() }
        if (cached.isNotEmpty()) emit(Result.Success(cached))

        try {
            val remote = api.searchCocktails(query).drinks.orEmpty()
            remote.forEach { dao.upsert(it.toEntity()) }
            emit(Result.Success(remote))
        } catch (e: Exception) {
            if (cached.isEmpty()) emit(Result.Error("Нет сети и нет кэша: ${e.message}", e))
        }
    }.flowOn(Dispatchers.IO)

    suspend fun detail(id: String): Result<Cocktail> = withContext(Dispatchers.IO) {
        val cached = dao.byId(id)
        if (cached != null) {
            try {
                val fresh = api.lookupCocktail(id).drinks?.firstOrNull()
                if (fresh != null) {
                    dao.upsert(fresh.toEntity(isFavorite = cached.isFavorite))
                    return@withContext Result.Success(fresh)
                }
            } catch (_: Exception) { /* оффлайн — оставляем кэш */ }
            return@withContext Result.Success(cached.toCocktail())
        }
        try {
            val fresh = api.lookupCocktail(id).drinks?.firstOrNull()
                ?: return@withContext Result.Error("Коктейль не найден")
            dao.upsert(fresh.toEntity())
            Result.Success(fresh)
        } catch (e: Exception) {
            Result.Error("Ошибка сети: ${e.message}", e)
        }
    }

    fun favorites(): Flow<List<CocktailEntity>> = dao.favorites()

    suspend fun toggleFavorite(cocktail: Cocktail) = withContext(Dispatchers.IO) {
        val existing = dao.byId(cocktail.id)
        if (existing != null) dao.setFavorite(cocktail.id, !existing.isFavorite)
        else dao.upsert(cocktail.toEntity(isFavorite = true))
    }

    suspend fun isFavorite(id: String): Boolean = withContext(Dispatchers.IO) {
        dao.byId(id)?.isFavorite ?: false
    }

    private fun Cocktail.toEntity(isFavorite: Boolean = false) = CocktailEntity(
        id = id, name = name, thumbnail = thumbnail, instructions = instructions,
        category = category, alcoholic = alcoholic, glass = glass,
        ingredientsJson = gson.toJson(ingredients()), isFavorite = isFavorite
    )

    private fun CocktailEntity.toCocktail() = Cocktail(
        id = id, name = name, thumbnail = thumbnail, instructions = instructions,
        category = category, alcoholic = alcoholic, glass = glass,
        ingredient1 = null, ingredient2 = null, ingredient3 = null,
        ingredient4 = null, ingredient5 = null,
        measure1 = null, measure2 = null, measure3 = null, measure4 = null, measure5 = null
    )
}
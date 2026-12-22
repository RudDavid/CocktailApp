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
import com.example.cocktailapp.data.translator.CocktailTranslator

class CocktailRepository(
    private val api: CocktailApi,
    private val dao: CocktailDao
) {
    private val gson = Gson()

    // "Сначала кэш, потом сеть": отдаём кэш, затем обновляем из сети
    fun search(query: String): Flow<Result<List<Cocktail>>> = flow {
        val cached = dao.searchCached(query).map { it.toCocktail().translated() }
        if (cached.isNotEmpty()) emit(Result.Success(cached))

        val apiQuery = CocktailTranslator.toEnglishQuery(query)

        try {
            val remoteOriginal = api.searchCocktails(query).drinks.orEmpty()
            remoteOriginal.forEach { dao.upsert(it.toEntity()) }
            emit(Result.Success(remoteOriginal.map { it.translated() }))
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
                    return@withContext Result.Success(fresh.translated())
                }
            } catch (_: Exception) { /* оффлайн — оставляем кэш */ }
            return@withContext Result.Success(cached.toCocktail().translated())
        }
        try {
            val fresh = api.lookupCocktail(id).drinks?.firstOrNull()
                ?: return@withContext Result.Error("Коктейль не найден")
            dao.upsert(fresh.toEntity())
            Result.Success(fresh.translated())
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

    private fun Cocktail.translated(): Cocktail = copy(
        name = CocktailTranslator.translateName(name) ?: name,
        category = CocktailTranslator.translateCategory(category),
        alcoholic = CocktailTranslator.translateAlcoholic(alcoholic),
        glass = CocktailTranslator.translateGlass(glass),
        instructions = CocktailTranslator.translateInstructions(instructions),
        ingredient1 = CocktailTranslator.translateIngredient(ingredient1),
        ingredient2 = CocktailTranslator.translateIngredient(ingredient2),
        ingredient3 = CocktailTranslator.translateIngredient(ingredient3),
        ingredient4 = CocktailTranslator.translateIngredient(ingredient4),
        ingredient5 = CocktailTranslator.translateIngredient(ingredient5),
        measure1 = CocktailTranslator.translateMeasure(measure1),
        measure2 = CocktailTranslator.translateMeasure(measure2),
        measure3 = CocktailTranslator.translateMeasure(measure3),
        measure4 = CocktailTranslator.translateMeasure(measure4),
        measure5 = CocktailTranslator.translateMeasure(measure5)
    )
}
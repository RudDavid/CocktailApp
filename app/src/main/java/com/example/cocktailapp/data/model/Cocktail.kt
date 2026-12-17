package com.example.cocktailapp.data.model

import com.google.gson.annotations.SerializedName

data class CocktailResponse(
    @SerializedName("drinks") val drinks: List<Cocktail>?
)

data class Cocktail(
    @SerializedName("idDrink") val id: String,
    @SerializedName("strDrink") val name: String,
    @SerializedName("strDrinkThumb") val thumbnail: String?,
    @SerializedName("strInstructions") val instructions: String?,
    @SerializedName("strCategory") val category: String?,
    @SerializedName("strAlcoholic") val alcoholic: String?,
    @SerializedName("strGlass") val glass: String?,
    @SerializedName("strIngredient1") val ingredient1: String?,
    @SerializedName("strIngredient2") val ingredient2: String?,
    @SerializedName("strIngredient3") val ingredient3: String?,
    @SerializedName("strIngredient4") val ingredient4: String?,
    @SerializedName("strIngredient5") val ingredient5: String?,
    @SerializedName("strMeasure1") val measure1: String?,
    @SerializedName("strMeasure2") val measure2: String?,
    @SerializedName("strMeasure3") val measure3: String?,
    @SerializedName("strMeasure4") val measure4: String?,
    @SerializedName("strMeasure5") val measure5: String?
) {
    fun ingredients(): List<Pair<String, String>> = buildList {
        ingredient1?.let { add(it to (measure1 ?: "")) }
        ingredient2?.let { add(it to (measure2 ?: "")) }
        ingredient3?.let { add(it to (measure3 ?: "")) }
        ingredient4?.let { add(it to (measure4 ?: "")) }
        ingredient5?.let { add(it to (measure5 ?: "")) }
    }
}
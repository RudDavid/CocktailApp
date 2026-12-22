package com.example.cocktailapp.data.translator

object CocktailTranslator {

    private val names = mapOf(
        "Martini" to "Мартини",
        "Margarita" to "Маргарита",
        "Mojito" to "Мохито",
        "Negroni" to "Негрони",
        "Old Fashioned" to "Олд Фэшн",
        "Daiquiri" to "Дайкири",
        "Cosmopolitan" to "Космополитен",
        "Manhattan" to "Манхэттен",
        "Bloody Mary" to "Кровавая Мэри",
        "Mai Tai" to "Май Тай",
        "Whiskey Sour" to "Виски Сауэр",
        "Piña Colada" to "Пина Колада",
        "Mint Julep" to "Минт Джулеп",
        "Gin Tonic" to "Джин Тоник",
        "Moscow Mule" to "Москоу Мул",
        "Cuba Libre" to "Куба Либре",
        "Screwdriver" to "Отвертка",
        "White Russian" to "Белый русский",
        "Black Russian" to "Черный русский",
        "Tequila Sunrise" to "Текила Санрайз",
        "Sex on the Beach" to "Секс на пляже",
        "Blue Lagoon" to "Голубая лагуна",
        "Long Island Tea" to "Лонг Айленд Айс Ти",
        "Aperol Spritz" to "Апероль Шприц",
        "Zombie" to "Зомби",
        "Hurricane" to "Харрикейн"
    )

    private val categories = mapOf(
        "Ordinary Drink" to "Обычный напиток",
        "Cocktail" to "Коктейль",
        "Shake" to "Шейк",
        "Other/Unknown" to "Другое",
        "Cocoa" to "Какао",
        "Shot" to "Шот",
        "Coffee / Tea" to "Кофе / Чай",
        "Homemade Liqueur" to "Домашний ликёр",
        "Punch / Party Drink" to "Пунш",
        "Beer" to "Пиво",
        "Soft Drink" to "Безалкогольный",
        "Soft Drink / Soda" to "Безалкогольный / Газировка"
    )

    private val alcoholic = mapOf(
        "Alcoholic" to "Алкогольный",
        "Non alcoholic" to "Безалкогольный",
        "Optional alcohol" to "Опционально алкогольный"
    )

    private val glasses = mapOf(
        "Cocktail glass" to "Бокал для коктейля",
        "Highball glass" to "Хайбол",
        "Old-fashioned glass" to "Олд Фэшн",
        "Martini Glass" to "Бокал Мартини",
        "Margarita glass" to "Бокал Маргарита",
        "Collins glass" to "Коллинз",
        "Hurricane glass" to "Харрикейн",
        "Shot glass" to "Шот",
        "Wine Glass" to "Винный бокал",
        "Champagne flute" to "Шампанское флюте",
        "Coffee mug" to "Кофейная кружка",
        "Pint glass" to "Пинта",
        "Beer mug" to "Пивная кружка",
        "Copper mug" to "Медная кружка",
        "Punch bowl" to "Пуншевая чаша"
    )

    private val ingredients = mapOf(
        "Tequila" to "Текила",
        "Triple sec" to "Трипл сек",
        "Lime juice" to "Сок лайма",
        "Lemon juice" to "Сок лимона",
        "Salt" to "Соль",
        "Sugar" to "Сахар",
        "Ice" to "Лёд",
        "Mint" to "Мята",
        "Rum" to "Ром",
        "Light rum" to "Светлый ром",
        "Dark rum" to "Тёмный ром",
        "Vodka" to "Водка",
        "Gin" to "Джин",
        "Whiskey" to "Виски",
        "Bourbon" to "Бурбон",
        "Scotch" to "Шотландский виски",
        "Cointreau" to "Куантро",
        "Soda water" to "Газированная вода",
        "Club soda" to "Содовая",
        "Cola" to "Кола",
        "Coca-Cola" to "Кока-Кола",
        "Orange juice" to "Апельсиновый сок",
        "Cranberry juice" to "Клюквенный сок",
        "Pineapple juice" to "Ананасовый сок",
        "Grenadine" to "Гренадин",
        "Simple syrup" to "Сахарный сироп",
        "Powdered sugar" to "Сахарная пудра",
        "Egg white" to "Белок яйца",
        "Egg" to "Яйцо",
        "Cream" to "Сливки",
        "Milk" to "Молоко",
        "Coconut milk" to "Кокосовое молоко",
        "Coconut cream" to "Кокосовые сливки",
        "Pineapple" to "Ананас",
        "Orange" to "Апельсин",
        "Lemon" to "Лимон",
        "Lime" to "Лайм",
        "Cherry" to "Вишня",
        "Olive" to "Оливка",
        "Celery" to "Сельдерей",
        "Tomato juice" to "Томатный сок",
        "Worcestershire sauce" to "Вустерширский соус",
        "Tabasco sauce" to "Соус Табаско",
        "Black pepper" to "Чёрный перец",
        "Angostura bitters" to "Ангостура биттер",
        "Bitters" to "Биттер",
        "Vermouth" to "Вермут",
        "Dry Vermouth" to "Сухой вермут",
        "Sweet Vermouth" to "Сладкий вермут",
        "Campari" to "Кампари",
        "Aperol" to "Апероль",
        "Prosecco" to "Просекко",
        "Champagne" to "Шампанское",
        "Peach schnapps" to "Персиковый шнапс",
        "Blue Curacao" to "Блю Кюрасао",
        "Kahlua" to "Калуа",
        "Baileys irish cream" to "Бейлис",
        "Amaretto" to "Амаретто",
        "Coffee" to "Кофе",
        "Espresso" to "Эспрессо",
        "Tea" to "Чай",
        "Ginger ale" to "Имбирный эль",
        "Ginger beer" to "Имбирное пиво",
        "Tonic water" to "Тоник",
        "Water" to "Вода",
        "Sparkling water" to "Газированная вода",
        "Honey" to "Мёд",
        "Cinnamon" to "Корица",
        "Nutmeg" to "Мускатный орех",
        "Vanilla" to "Ваниль",
        "Chocolate" to "Шоколад",
        "Strawberry" to "Клубника",
        "Raspberry" to "Малина",
        "Blackberry" to "Ежевика",
        "Blueberry" to "Голубика",
        "Watermelon" to "Арбуз",
        "Cucumber" to "Огурец",
        "Basil" to "Базилик",
        "Rosemary" to "Розмарин",
        "Thyme" to "Тимьян"
    )

    private val measures = mapOf(
        "oz" to "унц.",
        "cl" to "сл",
        "ml" to "мл",
        "dash" to "дэш",
        "tsp" to "ч.л.",
        "tbsp" to "ст.л.",
        "cup" to "чашка",
        "glass" to "бокал",
        "bottle" to "бутылка",
        "can" to "банка",
        "slice" to "ломтик",
        "wedge" to "долька",
        "twist" to "твист",
        "splash" to "брызги",
        "fill" to "до верха",
        "top" to "сверху",
        "garnish" to "украшение"
    )

    fun translateName(text: String?): String? = text?.let { names[it] ?: it }
    fun translateCategory(text: String?): String? = text?.let { categories[it] ?: it }
    fun translateAlcoholic(text: String?): String? = text?.let { alcoholic[it] ?: it }
    fun translateGlass(text: String?): String? = text?.let { glasses[it] ?: it }
    fun translateIngredient(text: String?): String? = text?.let { ingredients[it] ?: it }

    fun translateMeasure(text: String?): String? {
        if (text.isNullOrBlank()) return text
        var result: String = text
        for ((en, ru) in measures) {
            result = result.replace(en, ru, ignoreCase = true)
        }
        return result
    }

    fun translateInstructions(text: String?): String? = text

    private val namesReverse: Map<String, String> = names.entries.associate { (en, ru) -> ru.lowercase() to en }

    fun toEnglishQuery(query: String): String {
        val q = query.trim().lowercase()
        return namesReverse[q] ?: query
    }
}
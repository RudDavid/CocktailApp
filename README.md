# CocktailApp — Рецепты коктейлей (TheCocktailDB)

Семестровая работа по мобильной разработке на **Jetpack Compose**.  
Приложение получает рецепты коктейлей по сети, кэширует их в Room, поддерживает избранное и оффлайн-режим.

## 👥 Команда и распределение работы

| Участник | Роль | Модуль | Ветка |
|----------|------|--------|-------|
| **Руднев** (`RudDavid`) | Data layer | `data/**`, `domain/**` | `feature/data-layer` |
| **Коновалов** (`H1dra5-sys`) | UI layer | `ui/**`, `MainActivity.kt` | `feature/ui-layer` |

**Что сделал A:**
- Retrofit API (`CocktailApi`), модели (`Cocktail`, `CocktailResponse`)
- Room: `CocktailEntity`, `CocktailDao`, `AppDatabase`
- `CocktailRepository` со стратегией «сначала кэш, потом сеть»
- `sealed class Result<T>` для обработки успеха/ошибки

**Что сделал B:**
- `UiState` data-классы для экранов поиска, деталей, избранного
- ViewModel с обработкой событий через `onEvent`
- Compose-экраны: `SearchScreen`, `DetailScreen`, `FavoritesScreen`
- Переиспользуемые компоненты (`CocktailCard`, `LoadingBox`, `ErrorBox`)
- Навигация `AppNavHost` с передачей `cocktailId`

## 📱 Функциональность

- **Поиск коктейлей** с debounce 300 мс через `Flow` (`debounce → distinctUntilChanged → flatMapLatest`)
- **Экран деталей**: ингредиенты, инструкция, категория, бокал, картинка
- **Избранное**: хранение в Room, отображение списка
- **Кэширование**: повторное открытие деталей без сети показывает данные из Room
- **Состояния UI**: загрузка (`CircularProgressIndicator`), ошибка (`ErrorBox` с кнопкой «Повторить»), пустой список (`InfoBox`)

## 🏗 Архитектура (MVVM)

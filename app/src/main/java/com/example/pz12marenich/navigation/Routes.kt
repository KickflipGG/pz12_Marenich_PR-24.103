package com.example.pz12marenich.navigation

import kotlinx.serialization.Serializable

/**
 * Типобезопасные маршруты приложения (Navigation Compose + Kotlin Serialization).
 *
 * Создан: 17-12-2026
 * Автор: Участник №1
 */

/** Каталог фильмов. */
@Serializable
object HomeRoute

/** Экран деталей фильма с идентификатором. */
@Serializable
data class DetailRoute(val movieId: Int)

/** Список избранных фильмов. */
@Serializable
object FavoritesRoute

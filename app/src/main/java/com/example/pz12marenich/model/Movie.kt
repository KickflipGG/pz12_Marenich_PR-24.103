package com.example.pz12marenich.model

import androidx.annotation.DrawableRes

/**
 * Модель фильма каталога.
 *
 * Создан: 17-12-2026
 * Автор: Участник №1
 */
data class Movie(
    val id: Int,
    val title: String,
    val year: Int,
    val rating: Double,
    val genre: String,
    val description: String,
    @param:DrawableRes val imageRes: Int
)

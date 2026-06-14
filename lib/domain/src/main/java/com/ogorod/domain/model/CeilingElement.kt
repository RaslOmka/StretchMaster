package com.ogorod.domain.model

data class CeilingElement(
    val id: String,
    val name: String,         // Например: "Светильник GX53", "Ниша под штору ПК-5"
    val unit: String,         // Абсолютно любая строка: "шт.", "м.п.", "компл."
    val quantity: Double,     // Количество (дробное, чтобы можно было ввести 2.5 метра трека)
    val pricePerUnit: Double  // Цена из прайса за монтаж единицы
)
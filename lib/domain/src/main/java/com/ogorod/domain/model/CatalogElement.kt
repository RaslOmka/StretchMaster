package com.ogorod.domain.model

// То, что хранится в БД и отображается в списке услуг
data class CatalogElement(
    val id: String,          // UUID из базы данных
    val name: String,        // "Светильник GX53", "Ниша под штору ПК-5"
    val basePrice: Double,   // Цена за единицу
    val unit: String         // "шт.", "м.п."
)
package com.ogorod.domain.model

data class EstimateResult(
    val clientEstimate: List<EstimateItem>, // Позиции чека с ценами
    val technicalTask: RoomGeometry,        // Чистый чертеж без цен для монтажников
    val totalCost: Double                   // Итого сколько клиент должен заплатить
)

// Одна строчка в чеке клиента
data class EstimateItem(
    val name: String,       // Например: "Полотно MSD Evolution (Мат)"
    val quantity: Double,
    val unit: String,       // "кв.м.", "м.п.", "шт."
    val cost: Double        // Общая стоимость позиции (цена * кол-во)
)
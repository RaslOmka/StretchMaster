package com.ogorod.domain.model

data class ProfileType(
    val id: String,
    val name: String,              // Например: "EuroKRAAB теневой", "Контурный светодиодный"
    val basePricePerMeter: Double,  // Стоимость погонного метра (материал + работа)
    val uiColorHex: String         // Цвет линии для Canvas (например: "#000000" или "#00FF00")
)
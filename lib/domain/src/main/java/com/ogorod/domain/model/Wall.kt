package com.ogorod.domain.model

data class Wall(
    val id: String,
    val startPoint: Point2D,
    val endPoint: Point2D,
    val profileType: ProfileType? = null, // По умолчанию профиль не выбран
    val length: Double = 0.0 // Длина стены в метрах (будет рассчитываться автоматически)
)

package com.ogorod.domain.model

data class RoomGeometry(
    val points: List<Point2D> = emptyList(),
    val walls: List<Wall> = emptyList(),
    val totalArea: Double = 0.0, // Площадь потолка в кв.м.
    val totalPerimeter: Double = 0.0 // Периметр в погонных метрах
)

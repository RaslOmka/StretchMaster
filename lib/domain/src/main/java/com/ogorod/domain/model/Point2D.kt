package com.ogorod.domain.model

data class Point2D(
    val id: String,     // Уникальный ID точки (UUID)
    val x: Float,       // Позиция по горизонтали на экране
    val y: Float,       // Позиция по вертикали на экране
    val label: String   // Имя угла, которое сгенерирует программа (A, B, C...)
)
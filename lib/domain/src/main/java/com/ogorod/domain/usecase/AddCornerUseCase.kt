package com.ogorod.domain.usecase

import com.ogorod.domain.model.Point2D
import com.ogorod.domain.model.RoomGeometry

interface AddCornerUseCase {
    /**
     * Принимает текущую геометрию комнаты и координаты нового тапа (X, Y).
     * Возвращает обновленную геометрию с новой точкой и сгенерированной буквой-меткой.
     */
    fun execute(currentGeometry: RoomGeometry, x: Float, y: Float): RoomGeometry
}
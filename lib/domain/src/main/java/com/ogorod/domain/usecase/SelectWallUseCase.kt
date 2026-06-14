package com.ogorod.domain.usecase

import com.ogorod.domain.model.RoomGeometry
import com.ogorod.domain.model.Wall

interface SelectWallUseCase {
    /**
     * Определяет, на какую стену кликнул пользователь по координатам тапа (X, Y).
     * Возвращает конкретную стену или null, если промахнулся.
     */
    fun execute(geometry: RoomGeometry, clickX: Float, clickY: Float): Wall?
}
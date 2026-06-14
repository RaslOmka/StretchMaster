package com.ogorod.domain.usecase

import com.ogorod.domain.model.RoomGeometry
import com.ogorod.domain.model.CeilingElement
import com.ogorod.domain.model.CanvasProjectResult
import kotlinx.coroutines.flow.Flow

interface CalculateEstimateUseCase {
    /**
     * Берет всю геометрию комнаты, список доп. элементов и подтягивает актуальные цены из репозитория.
     * Возвращает поток (Flow) с готовыми расчетами (Смета для клиента + ТЗ для монтажников).
     */
    fun execute(geometry: RoomGeometry, elements: List<CeilingElement>): Flow<CanvasProjectResult>
}
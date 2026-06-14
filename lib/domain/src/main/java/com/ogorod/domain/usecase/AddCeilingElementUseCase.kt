package com.ogorod.domain.usecase

import com.ogorod.domain.model.CeilingElement
import com.ogorod.domain.model.ElementType

interface AddCeilingElementUseCase {
    /**
     * Добавляет элемент (например, 4 точечных светильника или 3 метра ниши под шторы).
     */
    fun execute(currentElements: List<CeilingElement>, type: ElementType, quantity: Int, length: Float = 0f): List<CeilingElement>
}
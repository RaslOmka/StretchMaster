package com.ogorod.domain.usecase

import com.ogorod.domain.model.CeilingElement
import com.ogorod.domain.model.CatalogElement

interface AddCeilingElementUseCase {
    /**
     * Принимает текущий список, выбранный элемент из каталога БД, количество или длину.
     * Возвращает обновленный список доп. элементов комнаты.
     */
    fun execute(
        currentElements: List<CeilingElement>,
        catalogItem: CatalogElement,
        quantity: Int,
        length: Float = 0f
    ): List<CeilingElement>
}
package com.ogorod.domain.usecase.internal

import com.ogorod.domain.model.CeilingElement
import com.ogorod.domain.model.CatalogElement
import com.ogorod.domain.usecase.AddCeilingElementUseCase
import java.util.UUID

internal class AddCeilingElementUseCaseImpl : AddCeilingElementUseCase {

    override fun execute(
        currentElements: List<CeilingElement>,
        catalogItem: CatalogElement,
        quantity: Int,
        length: Float
    ): List<CeilingElement> {
        // Если единица измерения — погонные метры, берем длину с экрана. Иначе — штуки.
        val finalQuantity = if (catalogItem.unit == "м.п.") length.toDouble() else quantity.toDouble()
        if (finalQuantity <= 0.0) return currentElements

        val newElement = CeilingElement(
            id = UUID.randomUUID().toString(),
            name = catalogItem.name,
            unit = catalogItem.unit,
            quantity = finalQuantity,
            pricePerUnit = catalogItem.basePrice
        )
        return currentElements + newElement
    }
}
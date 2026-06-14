package com.ogorod.domain.usecase.internal

import com.ogorod.domain.model.RoomGeometry
import com.ogorod.domain.model.CeilingElement
import com.ogorod.domain.model.EstimateResult  // Используем твою реальную модель!
import com.ogorod.domain.model.EstimateItem
import com.ogorod.domain.usecase.CalculateEstimateUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

internal class CalculateEstimateUseCaseImpl : CalculateEstimateUseCase {

    override fun execute(geometry: RoomGeometry, elements: List<CeilingElement>): Flow<EstimateResult> = flow {
        val invoiceItems = mutableListOf<EstimateItem>()
        var totalCost = 0.0

        // 1. Считаем стоимость самого натяжного полотна
        if (geometry.totalArea > 0.0) {
            val canvasCost = geometry.totalArea * 500.0 // Базовая цена, позже заберем из настроек
            totalCost += canvasCost
            invoiceItems.add(
                EstimateItem(
                    name = "Натяжное полотно (Мат/Глянец)",
                    quantity = geometry.totalArea,
                    unit = "кв.м.",
                    cost = canvasCost
                )
            )
        }

        // 2. Считаем стоимость профилей (багетов) для каждой стены
        for (wall in geometry.walls) {
            val profile = wall.profileType
            val profileName = profile?.name ?: "Профиль стандартный (ПВХ)"
            val pricePerMeter = profile?.basePricePerMeter ?: 150.0 // Дефолт, если не выбран

            val wallCost = wall.length * pricePerMeter
            totalCost += wallCost

            invoiceItems.add(
                EstimateItem(
                    name = "Установка профиля ($profileName)",
                    quantity = wall.length,
                    unit = "м.п.",
                    cost = wallCost
                )
            )
        }

        // 3. Считаем стоимость всех добавленных доп. элементов (люстры, светильники, ниши)
        for (element in elements) {
            val elementCost = element.pricePerUnit * element.quantity
            totalCost += elementCost

            invoiceItems.add(
                EstimateItem(
                    name = element.name,
                    quantity = element.quantity,
                    unit = element.unit,
                    cost = elementCost
                )
            )
        }

        // Отправляем итоговый результат в поток (Flow)
        emit(
            EstimateResult(
                clientEstimate = invoiceItems,
                technicalTask = geometry, // Чистый чертеж для монтажников
                totalCost = totalCost
            )
        )
    }
}
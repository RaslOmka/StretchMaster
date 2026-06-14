package com.ogorod.domain.repository

import com.ogorod.domain.model.ProfileType
import com.ogorod.domain.model.CeilingElement
import kotlinx.coroutines.flow.Flow

interface PriceRepository {
    // Получить все типы профилей, которые настроил замерщик
    fun getAvailableProfiles(): Flow<List<ProfileType>>

    // Сохранить или обновить профиль в базе данных
    suspend fun saveProfileType(profile: ProfileType)

    // Удалить профиль из каталога
    suspend fun deleteProfileType(profileId: String)

    // Получить шаблонные комплектующие (люстры, трубы) с их базовыми ценами
    fun getCatalogElements(): Flow<List<CeilingElement>>

    // Обновить цену конкретной работы или элемента
    suspend fun saveCatalogElement(element: CeilingElement)
}
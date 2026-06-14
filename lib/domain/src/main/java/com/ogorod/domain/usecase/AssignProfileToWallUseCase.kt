package com.ogorod.domain.usecase

import com.ogorod.domain.model.RoomGeometry
import com.ogorod.domain.model.Wall
import com.ogorod.domain.model.ProfileType

interface AssignProfileToWallUseCase {
    /**
     * Назначает выбранный тип профиля (например, теневой, парящий) на определенную стену.
     */
    fun execute(currentGeometry: RoomGeometry, targetWall: Wall, profile: ProfileType): RoomGeometry
}
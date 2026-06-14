package com.ogorod.domain.usecase

interface AssignProfileToWallUseCase {
    /**
     * Назначает выбранный тип профиля (например, теневой, парящий) на определенную стену.
     */
    fun execute(currentGeometry: RoomGeometry, targetWall: Wall, profile: ProfileType): RoomGeometry
}
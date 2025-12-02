package rmc.domain.repositories

import rmc.domain.entities.RenterRequestEntity
import rmc.domain.valueobjects.user.UserId

interface RenterRequestRepositoryInterface {
    fun save(request: RenterRequestEntity): RenterRequestEntity

    fun getRequest(userId: UserId): RenterRequestEntity?

    fun getAllOpen(): List<RenterRequestEntity>
}

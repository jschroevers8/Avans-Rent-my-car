package rmc.domain.repositories

import kotlinx.datetime.LocalDateTime
import rmc.domain.entities.RentalEntity
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.domain.valueobjects.rental.RentalId
import rmc.domain.valueobjects.user.UserId

interface RentalRepositoryInterface {
    fun findById(id: RentalId): RentalEntity?

    fun findAllByAdvertisementId(advertisementId: AdvertisementId): List<RentalEntity>
    fun findAllByUserId(userId: UserId): List<RentalEntity>

    fun save(rental: RentalEntity): RentalEntity

    fun findOverlapping(
        advertisementId: AdvertisementId,
        pickUpDate: LocalDateTime,
        returningDate: LocalDateTime,
        excludeRentalId: RentalId? = null,
    ): RentalEntity?
}

package rmc.domain.factories

import kotlinx.datetime.LocalDateTime
import rmc.domain.entities.RentalEntity
import rmc.domain.entities.RentalStatus
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.domain.valueobjects.user.UserId

class RentalFactory {
    fun create(
        userId: UserId,
        advertisementId: AdvertisementId,
        pickUpDate: LocalDateTime,
        returningDate: LocalDateTime,
    ): RentalEntity =
        RentalEntity(
            userId = userId,
            advertisementId = advertisementId,
            rentalStatus = RentalStatus.PENDING,
            pickUpDate = pickUpDate,
            returningDate = returningDate,
        )
}

package rmc.domain.validations.advertisement

import kotlinx.datetime.LocalDateTime
import rmc.domain.exceptions.AdvertisementAlreadyExistsForPeriodException
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.domain.valueobjects.car.CarId

class AdvertisementAvailabilityValidator(
    private val advertisementRepository: AdvertisementRepositoryInterface,
) {
    fun validate(
        carId: CarId,
        from: LocalDateTime,
        until: LocalDateTime,
        excludeAdvertisementId: AdvertisementId? = null,
    ) {
        // TODO fix dit
        val overlappingAd = advertisementRepository.findOverlapping(carId, from, until, excludeAdvertisementId)
        if (overlappingAd != null) {
            throw AdvertisementAlreadyExistsForPeriodException("Car already has an advertisement in this period")
        }
    }
}

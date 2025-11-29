package rmc.domain.validations.advertisement

import kotlinx.datetime.LocalDateTime
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.valueobjects.car.CarId

class AdvertisementAvailabilityValidator(
    private val advertisementRepository: AdvertisementRepositoryInterface,
) {
    fun validate(
        carId: CarId,
        from: LocalDateTime,
        until: LocalDateTime,
        excludeAdvertisementId: Int? = null,
    ) {
        val overlappingAd = advertisementRepository.findOverlapping(carId, from, until, excludeAdvertisementId)
        if (overlappingAd != null) {
            // TODO make custom exception
            throw IllegalArgumentException("Car already has an advertisement in this period")
        }
    }
}

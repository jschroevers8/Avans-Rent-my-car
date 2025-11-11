package rmc.domain.validations

import kotlinx.datetime.LocalDateTime
import rmc.domain.repositories.AdvertisementRepositoryInterface

class ExistingCarAdvertisementValidator(
    private val advertisementRepository: AdvertisementRepositoryInterface,
) {
    operator fun invoke(carId: Int, availableFrom: LocalDateTime, availableUntil: LocalDateTime) {
        val existingAdvertisement = advertisementRepository.findOneByCarIdAndDateRange(carId, availableFrom, availableUntil)

        if (existingAdvertisement != null) {
            throw IllegalArgumentException("An advertisement already exists for this car within the selected date range.")
        }
    }
}

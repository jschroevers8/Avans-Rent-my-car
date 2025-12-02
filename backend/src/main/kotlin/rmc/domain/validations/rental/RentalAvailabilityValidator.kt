package rmc.domain.validations.rental

import kotlinx.datetime.LocalDateTime
import rmc.domain.exceptions.RentalAlreadyExistsForPeriodException
import rmc.domain.repositories.RentalRepositoryInterface
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.domain.valueobjects.rental.RentalId

class RentalAvailabilityValidator(
    private val rentalRepository: RentalRepositoryInterface,
) {
    fun validate(
        advertisementId: AdvertisementId,
        pickUpDate: LocalDateTime,
        returningDate: LocalDateTime,
        excludeRentalId: RentalId? = null,
    ) {
        val overlappingAd = rentalRepository.findOverlapping(advertisementId, pickUpDate, returningDate, excludeRentalId)
        if (overlappingAd != null) {
            throw RentalAlreadyExistsForPeriodException("Advertisement already has an rental in this period")
        }
    }
}

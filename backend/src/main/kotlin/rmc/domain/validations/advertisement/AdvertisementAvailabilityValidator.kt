package rmc.domain.validations.advertisement

import kotlinx.datetime.LocalDateTime
import rmc.domain.exceptions.AdvertisementAlreadyExistsForPeriodException
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.valueobjects.address.AddressId
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.domain.valueobjects.car.CarId

class AdvertisementAvailabilityValidator(
    private val advertisementRepository: AdvertisementRepositoryInterface,
) {
    fun validate(
        carId: CarId,
        addressId: AddressId,
        from: LocalDateTime,
        until: LocalDateTime,
        excludeAdvertisementId: AdvertisementId? = null,
    ) {
        val overlappingAd = advertisementRepository.findOverlapping(carId, addressId, from, until, excludeAdvertisementId)
        if (overlappingAd != null) {
            throw AdvertisementAlreadyExistsForPeriodException("Car already has an advertisement in this period")
        }
    }
}

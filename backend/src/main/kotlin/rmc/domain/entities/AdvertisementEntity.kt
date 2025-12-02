package rmc.domain.entities

import kotlinx.datetime.LocalDateTime
import rmc.domain.valueobjects.address.AddressId
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.domain.valueobjects.car.CarId

data class AdvertisementEntity(
    val id: AdvertisementId? = null,
    val car: CarId,
    var address: AddressId,
    var availableFrom: LocalDateTime,
    var availableUntil: LocalDateTime,
    var price: Double,
) {
    fun update(
        newAddress: AddressId,
        newAvailableFrom: LocalDateTime,
        newAvailableUntil: LocalDateTime,
        newPrice: Double,
    ) {
        address = newAddress
        availableFrom = newAvailableFrom
        availableUntil = newAvailableUntil
        price = newPrice
    }

    fun canBeDeleted(rentals: List<RentalEntity>): Boolean =
        rentals.none { it.rentalStatus == RentalStatus.ACTIVE || it.rentalStatus == RentalStatus.PENDING }
}

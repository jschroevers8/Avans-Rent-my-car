package rmc.domain.entities

import kotlinx.datetime.LocalDateTime

data class AdvertisementEntity(
    val id: Int? = null,
    val car: CarEntity,
    var address: AddressEntity,
    var availableFrom: LocalDateTime,
    var availableUntil: LocalDateTime,
    var price: Double,
) {
    fun update(
        newAddress: AddressEntity,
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

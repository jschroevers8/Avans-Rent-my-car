package rmc.domain.factories

import kotlinx.datetime.LocalDateTime
import rmc.domain.entities.AddressEntity
import rmc.domain.entities.AdvertisementEntity
import rmc.domain.entities.CarEntity
import rmc.domain.valueobjects.address.PostalCode

class AdvertisementFactory {
    fun create(
        car: CarEntity,
        city: String,
        street: String,
        houseNumber: Int,
        subHouseNumber: String?,
        postalCode: String,
        availableFrom: LocalDateTime,
        availableUntil: LocalDateTime,
        price: Double,
    ): AdvertisementEntity {
        val address =
            AddressEntity(
                city = city,
                street = street,
                houseNumber = houseNumber,
                subHouseNumber = subHouseNumber,
                postalCode = PostalCode(postalCode),
            )

        return AdvertisementEntity(
            car = car,
            address = address,
            availableFrom = availableFrom,
            availableUntil = availableUntil,
            price = price,
        )
    }
}

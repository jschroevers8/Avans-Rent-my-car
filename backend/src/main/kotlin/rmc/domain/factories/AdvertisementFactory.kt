package rmc.domain.factories

import kotlinx.datetime.LocalDateTime
import rmc.domain.entities.AdvertisementEntity
import rmc.domain.valueobjects.address.AddressId
import rmc.domain.valueobjects.car.CarId

class AdvertisementFactory {
    fun create(
        carId: CarId,
        addressId: AddressId,
        availableFrom: LocalDateTime,
        availableUntil: LocalDateTime,
        price: Double,
    ): AdvertisementEntity {
        return AdvertisementEntity(
            car = carId,
            address = addressId,
            availableFrom = availableFrom,
            availableUntil = availableUntil,
            price = price,
        )
    }
}

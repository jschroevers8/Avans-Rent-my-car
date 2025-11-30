package rmc.infrastructure.mappers

import org.jetbrains.exposed.sql.ResultRow
import rmc.domain.entities.AdvertisementEntity
import rmc.domain.repositories.AddressRepositoryInterface
import rmc.domain.repositories.CarRepositoryInterface
import rmc.domain.valueobjects.address.AddressId
import rmc.domain.valueobjects.car.CarId
import rmc.infrastructure.tables.AdvertisementTable

fun ResultRow.toAdvertisementEntity(
    addressRepository: AddressRepositoryInterface,
    carRepository: CarRepositoryInterface,
): AdvertisementEntity {
    val addressId = this[AdvertisementTable.addressId]
    val address = addressId.let { addressRepository.findById(AddressId(addressId))!! }

    val carId = CarId(this[AdvertisementTable.carId])
    val car = carRepository.findById(carId)!!

    return AdvertisementEntity(
        id = this[AdvertisementTable.id],
        car = car,
        address = address,
        availableFrom = this[AdvertisementTable.availableFrom],
        availableUntil = this[AdvertisementTable.availableUntil],
        price = this[AdvertisementTable.price],
    )
}

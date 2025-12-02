package rmc.infrastructure.hydrators

import org.jetbrains.exposed.sql.ResultRow
import rmc.domain.entities.AdvertisementEntity
import rmc.domain.valueobjects.address.AddressId
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.domain.valueobjects.car.CarId
import rmc.infrastructure.tables.AdvertisementTable

fun ResultRow.hydrateAdvertisementEntity() =
    AdvertisementEntity(
        id = AdvertisementId(this[AdvertisementTable.id]),
        car = CarId(this[AdvertisementTable.carId]),
        address = AddressId(this[AdvertisementTable.addressId]),
        availableFrom = this[AdvertisementTable.availableFrom],
        availableUntil = this[AdvertisementTable.availableUntil],
        price = this[AdvertisementTable.price],
    )

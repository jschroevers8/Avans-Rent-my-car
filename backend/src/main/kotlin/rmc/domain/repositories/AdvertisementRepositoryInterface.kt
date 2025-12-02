package rmc.domain.repositories

import kotlinx.datetime.LocalDateTime
import rmc.domain.entities.AdvertisementEntity
import rmc.domain.valueobjects.address.AddressId
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.domain.valueobjects.car.CarId

interface AdvertisementRepositoryInterface {
    fun getAllAvailable(): List<AdvertisementEntity>

    fun findOneByCarId(carId: CarId): AdvertisementEntity?

    fun findById(id: AdvertisementId): AdvertisementEntity?

    fun findOverlapping(
        carId: CarId,
        addressId: AddressId,
        from: LocalDateTime,
        until: LocalDateTime,
        excludeAdvertisementId: AdvertisementId? = null,
    ): AdvertisementEntity?

    fun save(advertisement: AdvertisementEntity): AdvertisementEntity

    fun delete(id: AdvertisementId): Boolean
}

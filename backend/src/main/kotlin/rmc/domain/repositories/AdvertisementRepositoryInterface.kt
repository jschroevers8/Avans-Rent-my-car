package rmc.domain.repositories

import kotlinx.datetime.LocalDateTime
import rmc.domain.entities.AdvertisementEntity
import rmc.domain.valueobjects.car.CarId

interface AdvertisementRepositoryInterface {
    fun getAllAvailable(): List<AdvertisementEntity>

    fun findOneByCarId(carId: CarId): AdvertisementEntity?

    fun findById(id: Int): AdvertisementEntity?

    fun findOverlapping(
        carId: CarId,
        from: LocalDateTime,
        until: LocalDateTime,
        excludeAdvertisementId: Int? = null,
    ): AdvertisementEntity?

    fun save(advertisement: AdvertisementEntity): AdvertisementEntity

    fun delete(id: Int): Boolean
}

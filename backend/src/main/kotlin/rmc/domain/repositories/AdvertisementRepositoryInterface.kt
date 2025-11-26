package rmc.domain.repositories

import rmc.domain.entities.AdvertisementEntity
import rmc.domain.valueobjects.car.CarId

interface AdvertisementRepositoryInterface {
    fun getAllAvailable(): List<AdvertisementEntity>

    fun findOneByCarId(carId: CarId): AdvertisementEntity?

    fun findById(id: Int): AdvertisementEntity?

    fun save(advertisement: AdvertisementEntity): AdvertisementEntity

    fun delete(id: Int): Boolean
}

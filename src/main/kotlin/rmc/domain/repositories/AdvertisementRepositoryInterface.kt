package rmc.domain.repositories

import rmc.domain.entities.AdvertisementEntity
import kotlinx.datetime.LocalDateTime

interface AdvertisementRepositoryInterface {
    fun getAllAvailable(): List<AdvertisementEntity>

    fun findOneByCarIdAndDateRange(carId: Int, startDate: LocalDateTime, endDate: LocalDateTime): AdvertisementEntity?

    fun findById(id: Int): AdvertisementEntity?

    fun save(advertisement: AdvertisementEntity): AdvertisementEntity

    fun delete(id: Int): Boolean
}

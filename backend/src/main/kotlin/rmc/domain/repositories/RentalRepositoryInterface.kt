package rmc.domain.repositories

import rmc.domain.entities.RentalEntity
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.domain.valueobjects.rental.RentalId

interface RentalRepositoryInterface {
    fun findById(id: RentalId): RentalEntity?

    fun findAllByAdvertisementId(advertisementId: AdvertisementId): List<RentalEntity>

    fun save(rental: RentalEntity): RentalEntity
}

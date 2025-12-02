package rmc.domain.repositories

import rmc.domain.entities.CarEntity
import rmc.domain.valueobjects.car.CarId
import rmc.domain.valueobjects.user.UserId

interface CarRepositoryInterface {
    fun getAllCarsByUserId(userId: UserId): List<CarEntity>

    fun findById(id: CarId): CarEntity?

    fun findByLicensePlate(licensePlate: String): CarEntity?

    fun save(car: CarEntity): CarEntity

    fun delete(id: CarId): Boolean

    fun getAll(): List<CarEntity>
}

package rmc.infrastructure.repositories

import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.update
import rmc.domain.entities.CarEntity
import rmc.domain.repositories.CarRepositoryInterface
import rmc.domain.valueobjects.car.CarId
import rmc.infrastructure.mappers.toCarEntity
import rmc.infrastructure.tables.CarImageTable
import rmc.infrastructure.tables.CarImageTable.image
import rmc.infrastructure.tables.CarImageTable.weight
import rmc.infrastructure.tables.CarTable

class CarRepository : CarRepositoryInterface {
    override fun getAllCarsByUserId(userId: Int): List<CarEntity> =
        transaction {
            CarTable
                .selectAll()
                .where { CarTable.userId eq userId }
                .map { it.toCarEntity() }
        }

    override fun findById(id: Int): CarEntity? =
        transaction {
            CarTable
                .selectAll()
                .where { CarTable.id eq id }
                .map { it.toCarEntity() }
                .singleOrNull()
        }

    override fun findByLicensePlate(licensePlate: String): CarEntity? =
        transaction {
            CarTable
                .selectAll()
                .where { CarTable.licensePlate eq licensePlate }
                .map { it.toCarEntity() }
                .singleOrNull()
        }

    override fun save(car: CarEntity): CarEntity = transaction {
        val carId =
            if (car.id == null) {
                CarTable.insert {
                    it[fuelType] = car.fuelType
                    it[userId] = car.userId
                    it[bodyType] = car.bodyType
                    it[brand] = car.brand
                    it[model] = car.model
                    it[modelYear] = car.modelYear.value
                    it[licensePlate] = car.licensePlate.value
                    it[mileage] = car.mileage
                    it[createdStamp] = car.createdStamp
                } get CarTable.id
            } else {
                CarTable.update({ CarTable.id eq car.id.value }) {
                    it[fuelType] = car.fuelType
                    it[userId] = car.userId
                    it[bodyType] = car.bodyType
                    it[brand] = car.brand
                    it[model] = car.model
                    it[modelYear] = car.modelYear.value
                    it[licensePlate] = car.licensePlate.value
                    it[mileage] = car.mileage
                    it[createdStamp] = car.createdStamp
                }

                car.id.value
            }

        CarImageTable.deleteWhere { CarImageTable.carId eq carId }

        car.carImages.forEach { img ->
            CarImageTable.insert {
                it[CarImageTable.carId] = carId
                it[image] = img.image
                it[weight] = img.weight
            }
        }

        car.copy(id = CarId(carId))
    }

    override fun delete(id: Int): Boolean =
        transaction {
            CarTable.deleteWhere { CarTable.id eq id } > 0
        }

    override fun getAll(): List<CarEntity> =
        transaction {
            CarTable.selectAll().map { it.toCarEntity() }
        }
}

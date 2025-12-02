package rmc.infrastructure.repositories

import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.update
import rmc.domain.entities.CarEntity
import rmc.domain.entities.CarImageEntity
import rmc.domain.repositories.CarRepositoryInterface
import rmc.domain.valueobjects.car.CarId
import rmc.domain.valueobjects.user.UserId
import rmc.infrastructure.hydrators.hydrateCarEntity
import rmc.infrastructure.tables.CarImageTable
import rmc.infrastructure.tables.CarTable

class CarRepository : CarRepositoryInterface {
    override fun getAllCarsByUserId(userId: UserId): List<CarEntity> =
        transaction {
            CarTable
                .selectAll()
                .where { CarTable.userId eq userId.value }
                .map { it.hydrateCarEntity() }
        }

    override fun findById(id: CarId): CarEntity? =
        transaction {
            val carRow =
                CarTable
                    .selectAll()
                    .where { CarTable.id eq id.value }
                    .singleOrNull()
                    ?: return@transaction null

            val car = carRow.hydrateCarEntity()

            val images =
                CarImageTable
                    .selectAll()
                    .where { CarImageTable.carId eq id.value }
                    .orderBy(CarImageTable.weight)
                    .map { imgRow ->
                        CarImageEntity(
                            id = imgRow[CarImageTable.id],
                            image = imgRow[CarImageTable.image],
                            weight = imgRow[CarImageTable.weight],
                        )
                    }

            images.forEach { car.addImage(it) }

            car
        }

    override fun findByLicensePlate(licensePlate: String): CarEntity? =
        transaction {
            CarTable
                .selectAll()
                .where { CarTable.licensePlate eq licensePlate }
                .map { it.hydrateCarEntity() }
                .singleOrNull()
        }

    override fun save(car: CarEntity): CarEntity =
        transaction {
            val carId =
                if (car.id == null) {
                    CarTable.insert {
                        it[fuelType] = car.fuelType
                        it[userId] = car.owner.userId.value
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
                        it[userId] = car.owner.userId.value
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

    override fun delete(id: CarId): Boolean =
        transaction {
            CarImageTable.deleteWhere { CarImageTable.carId eq id.value }

            CarTable.deleteWhere { CarTable.id eq id.value } > 0
        }

    override fun getAll(): List<CarEntity> =
        transaction {
            CarTable.selectAll().map { it.hydrateCarEntity() }
        }
}

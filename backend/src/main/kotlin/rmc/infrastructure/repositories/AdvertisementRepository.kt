package rmc.infrastructure.repositories

import kotlinx.datetime.LocalDateTime
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.SqlExpressionBuilder.lessEq
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import rmc.domain.entities.AdvertisementEntity
import rmc.domain.entities.RentalStatus
import rmc.domain.repositories.AddressRepositoryInterface
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.repositories.CarRepositoryInterface
import rmc.domain.valueobjects.car.CarId
import rmc.infrastructure.mappers.toAdvertisementEntity
import rmc.infrastructure.tables.AdvertisementTable
import rmc.infrastructure.tables.RentalTable

class AdvertisementRepository(
    private val addressRepository: AddressRepositoryInterface,
    private val carRepository: CarRepositoryInterface,
) : AdvertisementRepositoryInterface {
    override fun getAllAvailable(): List<AdvertisementEntity> =
        transaction {
            val activeRentalAds =
                RentalTable
                    .select(RentalTable.advertisementId)
                    .where { RentalTable.rentalStatus eq RentalStatus.ACTIVE }

            AdvertisementTable
                .selectAll()
                .where { AdvertisementTable.id notInSubQuery activeRentalAds }
                .map { it.toAdvertisementEntity(addressRepository, carRepository) }
        }

    override fun findOneByCarId(carId: CarId): AdvertisementEntity? =
        transaction {
            AdvertisementTable
                .selectAll()
                .where { AdvertisementTable.carId eq carId.value }
                .map { it.toAdvertisementEntity(addressRepository, carRepository) }
                .singleOrNull()
        }

    override fun findById(id: Int): AdvertisementEntity? =
        transaction {
            AdvertisementTable
                .selectAll()
                .where { AdvertisementTable.id eq id }
                .map { it.toAdvertisementEntity(addressRepository, carRepository) }
                .singleOrNull()
        }

    override fun findOverlapping(
        carId: CarId,
        from: LocalDateTime,
        until: LocalDateTime,
        excludeAdvertisementId: Int?,
    ): AdvertisementEntity? =
        transaction {
            AdvertisementTable
                .selectAll()
                .where { AdvertisementTable.carId eq carId.value }
                .andWhere { AdvertisementTable.availableFrom lessEq from }
                .andWhere { AdvertisementTable.availableUntil lessEq until }
                .map { it.toAdvertisementEntity(addressRepository, carRepository) }
                .singleOrNull()
        }

    override fun save(advertisement: AdvertisementEntity): AdvertisementEntity =
        transaction {
            val addressId = advertisement.address.let { addressRepository.save(it).id!! }

            if (advertisement.id == null) {
                val id =
                    AdvertisementTable.insert {
                        it[carId] = advertisement.car.id?.value!!
                        it[AdvertisementTable.addressId] = addressId.value
                        it[availableFrom] = advertisement.availableFrom
                        it[availableUntil] = advertisement.availableUntil
                        it[price] = advertisement.price
                    } get AdvertisementTable.id

                return@transaction advertisement.copy(id = id)
            }

            AdvertisementTable.update({ AdvertisementTable.id eq advertisement.id }) {
                it[carId] = advertisement.car.id?.value!!
                it[AdvertisementTable.addressId] = addressId.value
                it[availableFrom] = advertisement.availableFrom
                it[availableUntil] = advertisement.availableUntil
                it[price] = advertisement.price
            }

            advertisement
        }

    override fun delete(id: Int): Boolean =
        transaction {
            AdvertisementTable.deleteWhere { AdvertisementTable.id eq id } > 0
        }
}

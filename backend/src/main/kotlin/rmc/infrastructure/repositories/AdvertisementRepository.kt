package rmc.infrastructure.repositories

import kotlinx.datetime.LocalDateTime
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import rmc.domain.entities.AdvertisementEntity
import rmc.domain.entities.RentalStatus
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.valueobjects.address.AddressId
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.domain.valueobjects.car.CarId
import rmc.infrastructure.hydrators.hydrateAdvertisementEntity
import rmc.infrastructure.tables.AdvertisementTable
import rmc.infrastructure.tables.RentalTable

class AdvertisementRepository : AdvertisementRepositoryInterface {
    override fun getAllAvailable(): List<AdvertisementEntity> =
        transaction {
            val activeRentalAds =
                RentalTable
                    .select(RentalTable.advertisementId)
                    .where { RentalTable.rentalStatus eq RentalStatus.ACTIVE }

            AdvertisementTable
                .selectAll()
                .where { AdvertisementTable.id notInSubQuery activeRentalAds }
                .map { it.hydrateAdvertisementEntity() }
        }

    override fun findOneByCarId(carId: CarId): AdvertisementEntity? =
        transaction {
            AdvertisementTable
                .selectAll()
                .where { AdvertisementTable.carId eq carId.value }
                .map { it.hydrateAdvertisementEntity() }
                .singleOrNull()
        }

    override fun findById(id: AdvertisementId): AdvertisementEntity? =
        transaction {
            AdvertisementTable
                .selectAll()
                .where { AdvertisementTable.id eq id.value }
                .map { it.hydrateAdvertisementEntity() }
                .singleOrNull()
        }

    override fun findOverlapping(
        carId: CarId,
        addressId: AddressId,
        from: LocalDateTime,
        until: LocalDateTime,
        excludeAdvertisementId: AdvertisementId?,
    ): AdvertisementEntity? =
        transaction {
            AdvertisementTable
                .selectAll()
                .where { AdvertisementTable.carId eq carId.value }
                .andWhere { AdvertisementTable.addressId eq addressId.value }
                .andWhere {
                    (AdvertisementTable.availableFrom less until) and
                        (AdvertisementTable.availableUntil greater from)
                }.apply {
                    if (excludeAdvertisementId != null) {
                        andWhere { AdvertisementTable.id neq excludeAdvertisementId.value }
                    }
                }.map { it.hydrateAdvertisementEntity() }
                .singleOrNull()
        }

    override fun save(advertisement: AdvertisementEntity): AdvertisementEntity =
        transaction {
            if (advertisement.id == null) {
                val id =
                    AdvertisementTable.insert {
                        it[carId] = advertisement.car.value
                        it[AdvertisementTable.addressId] = advertisement.address.value
                        it[availableFrom] = advertisement.availableFrom
                        it[availableUntil] = advertisement.availableUntil
                        it[price] = advertisement.price
                    } get AdvertisementTable.id

                return@transaction advertisement.copy(id = AdvertisementId(id))
            }

            AdvertisementTable.update({ AdvertisementTable.id eq advertisement.id.value }) {
                it[carId] = advertisement.car.value
                it[AdvertisementTable.addressId] = advertisement.address.value
                it[availableFrom] = advertisement.availableFrom
                it[availableUntil] = advertisement.availableUntil
                it[price] = advertisement.price
            }

            advertisement
        }

    override fun delete(id: AdvertisementId): Boolean =
        transaction {
            AdvertisementTable.deleteWhere { AdvertisementTable.id eq id.value } > 0
        }
}

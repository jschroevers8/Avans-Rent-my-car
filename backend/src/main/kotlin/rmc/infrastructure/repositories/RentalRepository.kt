package rmc.infrastructure.repositories

import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction
import rmc.domain.entities.RentalEntity
import rmc.domain.repositories.RentalRepositoryInterface
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.domain.valueobjects.rental.RentalId
import rmc.infrastructure.mappers.hydrateRentalEntity
import rmc.infrastructure.tables.RentalTable

class RentalRepository : RentalRepositoryInterface {
    override fun findById(id: RentalId): RentalEntity? =
        transaction {
            RentalTable
                .selectAll()
                .where { RentalTable.id eq id.value }
                .map { it.hydrateRentalEntity() }
                .singleOrNull()
        }

    override fun findAllByAdvertisementId(advertisementId: AdvertisementId): List<RentalEntity> =
        transaction {
            RentalTable
                .selectAll()
                .where { RentalTable.advertisementId eq advertisementId.value }
                .map { it.hydrateRentalEntity() }
        }

    override fun save(rental: RentalEntity): RentalEntity =
        transaction {
            if (rental.id == null) {
                val id =
                    RentalTable.insert {
                        it[userId] = rental.userId.value
                        it[advertisementId] = rental.advertisementId.value
                        it[rentalStatus] = rental.rentalStatus
                        it[pickUpDate] = rental.pickUpDate
                        it[returningDate] = rental.returningDate
                    } get RentalTable.id

                return@transaction rental.copy(id = RentalId(id))
            }

            RentalTable.update({ RentalTable.id eq rental.id.value }) {
                it[userId] = rental.userId.value
                it[advertisementId] = rental.advertisementId.value
                it[rentalStatus] = rental.rentalStatus
                it[pickUpDate] = rental.pickUpDate
                it[returningDate] = rental.returningDate
            }

            rental
        }
}

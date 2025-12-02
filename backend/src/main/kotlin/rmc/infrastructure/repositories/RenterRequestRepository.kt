package rmc.infrastructure.repositories

import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction
import rmc.domain.entities.RenterRequestEntity
import rmc.domain.entities.RenterRequestStatus
import rmc.domain.repositories.RenterRequestRepositoryInterface
import rmc.domain.valueobjects.user.UserId
import rmc.infrastructure.hydrators.hydrateRenterRequestEntity
import rmc.infrastructure.tables.RenterRequestTable

class RenterRequestRepository : RenterRequestRepositoryInterface {
    override fun save(request: RenterRequestEntity): RenterRequestEntity =
        transaction {
            val existing =
                RenterRequestTable
                    .selectAll()
                    .where { RenterRequestTable.userId eq request.userId.value }
                    .singleOrNull()

            if (existing == null) {
                RenterRequestTable.insert {
                    it[userId] = request.userId.value
                    it[status] = request.status
                }

                return@transaction request.copy()
            }

            RenterRequestTable.update({ RenterRequestTable.userId eq request.userId.value }) { row ->
                row[status] = request.status
            }

            request
        }

    override fun getRequest(userId: UserId): RenterRequestEntity? =
        transaction {
            return@transaction RenterRequestTable
                .selectAll()
                .where { RenterRequestTable.userId eq userId.value }
                .singleOrNull()
                ?.hydrateRenterRequestEntity()
        }

    override fun getAllOpen(): List<RenterRequestEntity> =
        transaction {
            return@transaction RenterRequestTable
                .selectAll()
                .where { RenterRequestTable.status eq RenterRequestStatus.PENDING }
                .map { it.hydrateRenterRequestEntity() }
        }
}

package rmc.infrastructure.hydrators

import org.jetbrains.exposed.sql.ResultRow
import rmc.domain.entities.RenterRequestEntity
import rmc.domain.valueobjects.user.UserId
import rmc.infrastructure.tables.RenterRequestTable

fun ResultRow.hydrateRenterRequestEntity() =
    RenterRequestEntity(
        userId = UserId(this[RenterRequestTable.userId]),
        status = this[RenterRequestTable.status],
    )

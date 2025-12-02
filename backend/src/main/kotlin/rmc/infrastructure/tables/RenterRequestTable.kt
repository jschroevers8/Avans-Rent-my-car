package rmc.infrastructure.tables

import org.jetbrains.exposed.sql.Table
import rmc.domain.entities.RenterRequestStatus

object RenterRequestTable : Table("renter_requests") {
    val userId = integer("user_id").references(UserTable.id)
    val status = enumerationByName("status", 20, RenterRequestStatus::class)

    override val primaryKey = PrimaryKey(userId)
}

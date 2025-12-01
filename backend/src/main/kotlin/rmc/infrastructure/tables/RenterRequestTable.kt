package rmc.infrastructure.tables

import org.jetbrains.exposed.sql.Table

object RenterRequestTable : Table("renter_requests") {
    val userId = integer("user_id").references(UserTable.id)
    val status = varchar("status", 20)

    override val primaryKey = PrimaryKey(userId)
}

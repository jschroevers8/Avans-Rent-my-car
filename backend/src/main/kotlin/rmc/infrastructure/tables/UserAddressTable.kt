package rmc.infrastructure.tables

import org.jetbrains.exposed.sql.Table

object UserAddressTable : Table("user_address") {
    val id = integer("id").autoIncrement()
    val userId = integer("user_id").references(UserTable.id)
    val addressId = integer("address_id").references(AddressTable.id)
    override val primaryKey = PrimaryKey(id)
}

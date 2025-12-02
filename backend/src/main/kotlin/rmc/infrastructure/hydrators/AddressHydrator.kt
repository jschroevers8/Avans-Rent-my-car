package rmc.infrastructure.hydrators

import org.jetbrains.exposed.sql.ResultRow
import rmc.domain.entities.AddressEntity
import rmc.domain.valueobjects.address.AddressId
import rmc.domain.valueobjects.address.PostalCode
import rmc.infrastructure.tables.AddressTable

fun ResultRow.hydrateAddressEntity() =
    AddressEntity(
        id = AddressId(this[AddressTable.id]),
        city = this[AddressTable.city],
        street = this[AddressTable.street],
        houseNumber = this[AddressTable.houseNumber],
        subHouseNumber = this[AddressTable.subHouseNumber],
        postalCode = PostalCode(this[AddressTable.postalCode]),
    )

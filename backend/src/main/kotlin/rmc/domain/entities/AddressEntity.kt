package rmc.domain.entities

import rmc.domain.valueobjects.address.AddressId
import rmc.domain.valueobjects.address.PostalCode

data class AddressEntity(
    val id: AddressId? = null,
    val city: String,
    val street: String,
    val houseNumber: Int,
    val subHouseNumber: String? = null,
    val postalCode: PostalCode,
)

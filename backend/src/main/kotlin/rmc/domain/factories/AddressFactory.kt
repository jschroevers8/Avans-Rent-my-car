package rmc.domain.factories

import rmc.domain.entities.AddressEntity
import rmc.domain.valueobjects.address.PostalCode

class AddressFactory {
    fun create(
        city: String,
        street: String,
        houseNumber: Int,
        subHouseNumber: String?,
        postalCode: String,
    ): AddressEntity =
        AddressEntity(
            city = city,
            street = street,
            houseNumber = houseNumber,
            subHouseNumber = subHouseNumber,
            postalCode = PostalCode(postalCode),
        )
}

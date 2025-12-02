package rmc.domain.repositories

import rmc.domain.entities.AddressEntity
import rmc.domain.valueobjects.address.AddressId
import rmc.domain.valueobjects.user.UserId

interface AddressRepositoryInterface {
    fun findById(id: AddressId): AddressEntity?

    fun save(address: AddressEntity): AddressEntity

    fun linkToUser(
        userId: UserId,
        addressId: AddressId,
    )
}

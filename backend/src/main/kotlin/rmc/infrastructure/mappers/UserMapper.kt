package rmc.infrastructure.mappers

import org.jetbrains.exposed.sql.ResultRow
import rmc.domain.entities.UserEntity
import rmc.domain.repositories.AddressRepositoryInterface
import rmc.domain.valueobjects.user.Email
import rmc.domain.valueobjects.user.Password
import rmc.domain.valueobjects.user.PhoneNumber
import rmc.domain.valueobjects.user.UserId
import rmc.infrastructure.tables.UserTable

fun ResultRow.toUserEntity(addressRepository: AddressRepositoryInterface): UserEntity {
    val addressId = this[UserTable.addressId]
    val address = addressId.let { addressRepository.findById(it)!! }

    return UserEntity(
        id = UserId(this[UserTable.id]),
        userType = this[UserTable.userType],
        address = address,
        email = Email(this[UserTable.email]),
        password = Password.fromHashed(this[UserTable.password]),
        firstName = this[UserTable.firstName],
        lastName = this[UserTable.lastName],
        phone = PhoneNumber(this[UserTable.phone]),
        userPoints = this[UserTable.userPoints],
    )
}

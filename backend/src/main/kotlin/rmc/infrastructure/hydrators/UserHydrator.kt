package rmc.infrastructure.hydrators

import org.jetbrains.exposed.sql.ResultRow
import rmc.domain.entities.UserEntity
import rmc.domain.valueobjects.user.Email
import rmc.domain.valueobjects.user.Password
import rmc.domain.valueobjects.user.PhoneNumber
import rmc.domain.valueobjects.user.UserId
import rmc.infrastructure.tables.UserTable

fun ResultRow.hydrateUserEntity(): UserEntity =
    UserEntity(
        id = UserId(this[UserTable.id]),
        userType = this[UserTable.userType],
        email = Email(this[UserTable.email]),
        password = Password.fromHashed(this[UserTable.password]),
        firstName = this[UserTable.firstName],
        lastName = this[UserTable.lastName],
        phone = PhoneNumber(this[UserTable.phone]),
        userPoints = this[UserTable.userPoints],
        renterRightsRequested = false,
    )

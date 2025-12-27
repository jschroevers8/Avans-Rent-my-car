package rmc.domain.factories

import rmc.domain.entities.UserEntity
import rmc.domain.entities.UserType
import rmc.domain.valueobjects.user.Email
import rmc.domain.valueobjects.user.Password
import rmc.domain.valueobjects.user.PhoneNumber

class UserFactory {
    fun create(
        email: String,
        password: String,
        firstName: String,
        lastName: String,
        phone: String,
    ): UserEntity =
        UserEntity(
            userType = UserType.CUSTOMER,
            email = Email(email),
            password = Password.create(password),
            firstName = firstName,
            lastName = lastName,
            phone = PhoneNumber(phone),
            userPoints = 0,
            renterRightsRequested = false,
        )
}

package rmc.domain.entities

import rmc.domain.exceptions.UnauthorizedOnlyAdminException
import rmc.domain.exceptions.UnauthorizedOnlyRentersException
import rmc.domain.valueobjects.user.Email
import rmc.domain.valueobjects.user.Password
import rmc.domain.valueobjects.user.PhoneNumber
import rmc.domain.valueobjects.user.UserId

data class UserEntity(
    val id: UserId? = null,
    var userType: UserType,
    val email: Email,
    val password: Password,
    val firstName: String,
    val lastName: String,
    val phone: PhoneNumber,
    val userPoints: Int,
    val addresses: List<AddressEntity> = emptyList(),
    val renterRightsRequested: Boolean,
) {
    fun ensureRenter() {
        if (this.userType != UserType.RENTER) {
            throw UnauthorizedOnlyRentersException("Only renters can add a car")
        }
    }

    fun ensureIsAdmin() {
        if (userType != UserType.ADMIN) {
            throw UnauthorizedOnlyAdminException("Not an admin")
        }
    }

    fun promoteToRenter() {
        userType = UserType.RENTER
    }
}

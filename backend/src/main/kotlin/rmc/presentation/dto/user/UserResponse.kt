package rmc.presentation.dto.user

import kotlinx.serialization.Serializable
import rmc.domain.entities.UserType
import rmc.presentation.dto.address.AddressResponse

@Serializable
data class UserResponse(
    val id: String,
    val userType: UserType,
    val addresses: List<AddressResponse>,
    val email: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val userPoints: Int,
    val renterRightsRequested: Boolean,
)

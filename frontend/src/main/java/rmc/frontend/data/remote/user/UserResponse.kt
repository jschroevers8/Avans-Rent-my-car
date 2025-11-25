package rmc.frontend.data.remote.user

import kotlinx.serialization.Serializable
import rmc.frontend.data.remote.address.AddressResponse

@Serializable
data class UserResponse(
    val id: Int,
    val userType: UserType,
    val address: AddressResponse,
    val email: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val userPoints: Int,
)

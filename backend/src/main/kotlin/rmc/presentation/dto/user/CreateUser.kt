package rmc.presentation.dto.user

import kotlinx.serialization.Serializable

@Serializable
data class CreateUser(
    val email: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
)

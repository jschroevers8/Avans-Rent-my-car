package rmc.frontend.data.advertisement.dto

import kotlinx.serialization.Serializable

@Serializable
data class AddressResponse(
    val city: String,
    val street: String,
    val number: String,
)

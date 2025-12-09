package rmc.frontend.data.remote.image

import kotlinx.serialization.Serializable

@Serializable
data class CreateCarImage(
    val image: String,
)

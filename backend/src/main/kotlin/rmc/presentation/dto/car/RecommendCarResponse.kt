package rmc.presentation.dto.car

import kotlinx.serialization.Serializable

@Serializable
data class RecommendCarResponse(
    val message: String,
    val carId: Int? = null,
)

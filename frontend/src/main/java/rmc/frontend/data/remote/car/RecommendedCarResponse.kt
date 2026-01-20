package rmc.frontend.data.remote.car

import kotlinx.serialization.Serializable

@Serializable
data class RecommendedCar(
    val message: String
)

@Serializable
data class RecommendedCarResponse(
    val message: String,
    val carId: Int? = null
)

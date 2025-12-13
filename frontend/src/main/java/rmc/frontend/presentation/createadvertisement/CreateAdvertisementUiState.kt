package rmc.frontend.presentation.createadvertisement

data class CreateAdvertisementUiState(
    val carId: String = "",
    val addressId: String = "",
    val availableFrom: String = "",
    val availableUntil: String = "",
    val price: String = ""
)

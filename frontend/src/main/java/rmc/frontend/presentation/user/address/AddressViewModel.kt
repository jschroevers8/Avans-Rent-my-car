package rmc.frontend.presentation.user.address

import rmc.frontend.presentation.framework.viewmodel.BaseViewModel
import rmc.frontend.repositories.UserRepository

class AddressViewModel(
    private val userRepository: UserRepository
) : BaseViewModel<AddressUiState>(AddressUiState()) {

    var onAddressSaved: (() -> Unit)? = null

    fun saveAddress() {
        if (uiState.validate(::setError)) {
            launchWithErrorHandling {

                val houseNumberInt = uiState.houseNumber.toIntOrNull()
                if (houseNumberInt == null) {
                    setError("House number must be numeric")
                    return@launchWithErrorHandling
                }

//                userRepository.saveAddress(
//                    city = uiState.city,
//                    street = uiState.street,
//                    houseNumber = houseNumberInt,
//                    subHouseNumber = uiState.subHouseNumber,
//                    postalCode = uiState.postalCode
//                )

                onAddressSaved?.invoke()
            }
        }
    }

    override fun setLoading(value: Boolean) {
        _uiState = uiState.copy(loading = value)
    }

    override fun setError(message: String?) {
        _uiState = uiState.copy(error = message)
    }
}

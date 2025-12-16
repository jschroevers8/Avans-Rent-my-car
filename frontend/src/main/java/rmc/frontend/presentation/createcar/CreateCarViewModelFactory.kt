package rmc.frontend.presentation.createcar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import rmc.frontend.data.local.AuthManager
import rmc.frontend.presentation.createcar.CreateCarViewModel
import rmc.frontend.presentation.login.LoginViewModel
import rmc.frontend.repositories.CarRepository
import rmc.frontend.repositories.UserRepository

class CreateCarViewModelFactory(
    private val carRepository: CarRepository,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CreateCarViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CreateCarViewModel(carRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

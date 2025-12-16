package rmc.frontend.presentation.createcar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import rmc.frontend.repositories.CarRepository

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

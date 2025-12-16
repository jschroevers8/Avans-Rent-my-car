package rmc.frontend.presentation.cars

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import rmc.frontend.repositories.AdvertisementRepository

class CarsViewModelFactory(
    private val advertisementRepository: AdvertisementRepository,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CarsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CarsViewModel(advertisementRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

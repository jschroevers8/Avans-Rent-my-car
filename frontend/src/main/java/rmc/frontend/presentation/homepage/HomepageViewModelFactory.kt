package rmc.frontend.presentation.homepage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import rmc.frontend.repositories.AdvertisementRepository

class HomepageViewModelFactory(
    private val advertisementRepository: AdvertisementRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomepageViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomepageViewModel(advertisementRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

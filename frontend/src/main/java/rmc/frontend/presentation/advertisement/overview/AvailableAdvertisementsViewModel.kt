package rmc.frontend.presentation.advertisement.overview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import rmc.frontend.data.remote.advertisement.AdvertisementResponse
import rmc.frontend.repositories.AdvertisementRepository

class AvailableAdvertisementsViewModel(
    private val advertisementRepository: AdvertisementRepository,
) : ViewModel() {

    var ads by mutableStateOf<List<AdvertisementResponse>>(emptyList())
        private set

    var loading by mutableStateOf(true)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    init {
        loadCars()
    }

    fun loadCars() {
        viewModelScope.launch {
            try {
                loading = true
                ads = advertisementRepository.getAllAdvertisements()
            } catch (e: Exception) {
                error = e.localizedMessage
            } finally {
                loading = false
            }
        }
    }
}

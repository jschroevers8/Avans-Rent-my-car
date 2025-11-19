package rmc.frontend.presentation.advertisement

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import rmc.frontend.data.advertisement.AdvertisementApi
import rmc.frontend.data.advertisement.dto.AdvertisementResponse

class CarsViewModel : ViewModel() {
    var ads by mutableStateOf<List<AdvertisementResponse>>(emptyList())
        private set

    var loading by mutableStateOf(true)
    var error by mutableStateOf<String?>(null)

    init {
        loadCars()
    }

    fun loadCars() {
        viewModelScope.launch {
            loading = true
            error = null
            try {
                ads = AdvertisementApi.getAdvertisements()
            } catch (e: Exception) {
                error = e.message
            } finally {
                loading = false
            }
        }
    }
}

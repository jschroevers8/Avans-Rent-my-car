package rmc.frontend.presentation.advertisement.overview.show

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import rmc.frontend.data.remote.advertisement.AdvertisementResponse
import rmc.frontend.repositories.AdvertisementRepository

class ShowAdvertisementViewModel(
    private val repository: AdvertisementRepository
) : ViewModel() {

    private val _advertisement = MutableStateFlow<AdvertisementResponse?>(null)
    val advertisement: StateFlow<AdvertisementResponse?> = _advertisement.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun loadAdvertisement(advertisementId: Int) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            try {
                _advertisement.value = repository.getAdvertisementById(advertisementId)
            } catch (e: Exception) {
                _error.value = e.message ?: "Er is iets misgegaan"
            } finally {
                _loading.value = false
            }
        }
    }
}

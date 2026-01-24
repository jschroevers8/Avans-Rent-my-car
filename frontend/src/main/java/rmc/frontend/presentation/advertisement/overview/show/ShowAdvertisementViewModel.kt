package rmc.frontend.presentation.advertisement.overview.show

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import rmc.frontend.data.local.AuthManagerInterface
import rmc.frontend.data.remote.advertisement.AdvertisementResponse
import rmc.frontend.presentation.advertisement.overview.general.uistates.AdvertisementUiState
import rmc.frontend.presentation.framework.viewmodel.BaseViewModel
import rmc.frontend.repositories.AdvertisementRepository

class ShowAdvertisementViewModel(
    private val advertisementRepository: AdvertisementRepository,
    authManager: AuthManagerInterface
) : BaseViewModel<ShowAdvertisementUiState>(ShowAdvertisementUiState()) {

    init {
        authManager.authTokenFlow.onEach { token ->
            _uiState = uiState.copy(isLoggedIn = token != null)
        }.launchIn(viewModelScope)
    }

    fun loadAdvertisement(advertisementId: Int) {
        launchWithErrorHandling {
            val fetchedAd: AdvertisementResponse = advertisementRepository.getAdvertisementById(advertisementId)
            val adUiState = AdvertisementUiState(
                id = fetchedAd.id,
                availableFrom = fetchedAd.availableFrom,
                availableUntil = fetchedAd.availableUntil,
                price = fetchedAd.price.toString(),
                address = fetchedAd.address,
                car = fetchedAd.car
            )
            _uiState = uiState.copy(advertisement = adUiState)
        }
    }

    override fun setLoading(value: Boolean) {
        _uiState = uiState.copy(loading = value)
    }

    override fun setError(message: String?) {
        _uiState = uiState.copy(error = message)
    }
}

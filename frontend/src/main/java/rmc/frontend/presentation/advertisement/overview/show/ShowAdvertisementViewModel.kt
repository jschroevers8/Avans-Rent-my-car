package rmc.frontend.presentation.advertisement.overview.show

import rmc.frontend.data.remote.advertisement.AdvertisementResponse
import rmc.frontend.presentation.advertisement.overview.general.uistates.AdvertisementUiState
import rmc.frontend.presentation.framework.viewmodel.BaseViewModel
import rmc.frontend.repositories.AdvertisementRepository

class ShowAdvertisementViewModel(
    private val advertisementRepository: AdvertisementRepository,
) : BaseViewModel<ShowAdvertisementUiState>(ShowAdvertisementUiState()) {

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

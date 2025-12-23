package rmc.frontend.presentation.advertisement.overview

import rmc.frontend.data.remote.advertisement.AdvertisementResponse
import rmc.frontend.presentation.advertisement.overview.general.uistates.AdvertisementUiState
import rmc.frontend.presentation.framework.viewmodel.BaseViewModel
import rmc.frontend.repositories.AdvertisementRepository

class AvailableAdvertisementsViewModel(
    private val advertisementRepository: AdvertisementRepository,
) : BaseViewModel<AvailableAdvertisementsUiState>(AvailableAdvertisementsUiState()) {

    init {
        loadAdvertisements()
    }

    fun loadAdvertisements() {
        launchWithErrorHandling {
            val fetchedAds: List<AdvertisementResponse> = advertisementRepository.getAllAdvertisements()
            val adsUiState = fetchedAds.map { ad ->
                AdvertisementUiState(
                    id = ad.id,
                    availableFrom = ad.availableFrom,
                    availableUntil = ad.availableUntil,
                    price = ad.price.toString(),
                    address = ad.address,
                    car = ad.car
                )
            }
            _uiState = uiState.copy(advertisements = adsUiState)
        }
    }

    override fun setLoading(value: Boolean) {
        _uiState = uiState.copy(loading = value)
    }

    override fun setError(message: String?) {
        _uiState = uiState.copy(error = message)
    }
}

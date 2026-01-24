package rmc.frontend.plugins.koin

import org.koin.core.module.dsl.*
import org.koin.dsl.module
import rmc.frontend.data.local.AuthManager
import rmc.frontend.data.local.AuthManagerInterface
import rmc.frontend.data.remote.ApiClient
import rmc.frontend.data.remote.KtorApi
import rmc.frontend.presentation.admin.renterrequests.AdminRenterRequestsViewModel
import rmc.frontend.presentation.advertisement.create.CreateAdvertisementViewModel
import rmc.frontend.presentation.advertisement.overview.show.ShowAdvertisementViewModel
import rmc.frontend.presentation.advertisement.overview.AvailableAdvertisementsViewModel
import rmc.frontend.presentation.car.create.CreateCarViewModel
import rmc.frontend.presentation.framework.camera.CameraService
import rmc.frontend.presentation.advertisement.overview.homepage.HomepageViewModel
import rmc.frontend.presentation.rental.create.CreateRentalViewModel
import rmc.frontend.presentation.car.personal.PersonalCarsViewModel
import rmc.frontend.presentation.car.personal.edit.EditPersonalCarsViewModel
import rmc.frontend.presentation.car.recommended.RecommendedCarViewModel
import rmc.frontend.presentation.rental.myrentals.MyRentalsViewModel
import rmc.frontend.presentation.rentaltrip.register.RegisterTripViewModel
import rmc.frontend.presentation.user.account.AccountViewModel
import rmc.frontend.presentation.user.address.AddressViewModel
import rmc.frontend.presentation.user.login.LoginViewModel
import rmc.frontend.presentation.user.signup.SignupViewModel
import rmc.frontend.repositories.AdvertisementRepository
import rmc.frontend.repositories.CarRepository
import rmc.frontend.repositories.RentalRepository
import rmc.frontend.repositories.UserRepository

val appModule = module {
    single { UserRepository(get()) }
    single { AdvertisementRepository(get()) }
    single { CarRepository(get()) }
    single { RentalRepository(get()) }
    single<ApiClient> { KtorApi(get()) }
    single<AuthManagerInterface> { AuthManager(get ()) }
    single { CameraService(get()) }

    viewModel { CreateAdvertisementViewModel(get(), get(), get()) }
    viewModel { AvailableAdvertisementsViewModel(get()) }
    viewModel { CreateCarViewModel(get()) }
    viewModel { PersonalCarsViewModel(get()) }
    viewModel { AccountViewModel(get(), get()) }
    viewModel { HomepageViewModel(get()) }
    viewModel { SignupViewModel(get()) }
    viewModel { AddressViewModel(get()) }
    viewModel { LoginViewModel(get(), get()) }
    viewModel { ShowAdvertisementViewModel(get(), get()) }
    viewModel { EditPersonalCarsViewModel(get()) }
    viewModel { AdminRenterRequestsViewModel(get()) }
    viewModel { CreateRentalViewModel(get()) }
    viewModel { MyRentalsViewModel(get()) }
    viewModel { RegisterTripViewModel(get()) }
    viewModel { RecommendedCarViewModel(get()) }
}

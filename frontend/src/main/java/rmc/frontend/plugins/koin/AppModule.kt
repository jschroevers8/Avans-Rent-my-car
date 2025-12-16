package rmc.frontend.plugins.koin

import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import rmc.frontend.data.local.AuthManager
import rmc.frontend.data.remote.KtorApi
import rmc.frontend.presentation.singlecar.SingleCarViewModel
import rmc.frontend.presentation.user.login.LoginViewModel
import rmc.frontend.presentation.user.signup.SignupViewModel
import rmc.frontend.repositories.AdvertisementRepository
import rmc.frontend.repositories.UserRepository

val appModule = module {
    single { UserRepository(get()) }
    single { AdvertisementRepository(get()) }
    single { KtorApi(get()) }
    single { AuthManager(get ()) }

    viewModel { SignupViewModel(get()) }
    viewModel { LoginViewModel(get(), get()) }
    viewModel { SingleCarViewModel(get()) }
}

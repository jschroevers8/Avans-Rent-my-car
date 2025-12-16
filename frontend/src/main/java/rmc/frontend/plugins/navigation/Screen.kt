import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName
import androidx.navigation3.runtime.NavKey

@Serializable
sealed interface Screen : NavKey {
    @Serializable
    @SerialName("login")
    data class Login(val targetScreen: Screen? = null) : Screen

    @Serializable
    @SerialName("signup")
    object Signup : Screen

    @Serializable
    @SerialName("homepage")
    object Homepage : Screen

    @Serializable
    @SerialName("cars")
    object Cars : Screen

    @Serializable
    @SerialName("notification")
    object Notification : Screen

    @Serializable
    @SerialName("account")
    object Account : Screen

    @Serializable
    @SerialName("create_dashboard")
    object CreateDashboard : Screen

    @Serializable
    @SerialName("create_car")
    object CreateCar : Screen

    @Serializable
    @SerialName("create_advertisement")
    object Advertisement : Screen

    @Serializable
    @SerialName("single_car")
    data class SingleCar(val carId: Int? = null) : Screen
}

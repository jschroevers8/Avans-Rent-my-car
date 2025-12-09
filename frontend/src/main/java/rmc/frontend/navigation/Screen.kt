import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName
import androidx.navigation3.runtime.NavKey

@Serializable
sealed interface Screen : NavKey {
    @Serializable
    @SerialName("login")
    object Login : Screen

    @Serializable
    @SerialName("signup")
    object Signup : Screen

    @Serializable
    @SerialName("create_car")
    object CreateCar : Screen

    @Serializable
    @SerialName("cars")
    object Cars : Screen
}

package rmc.frontend.presentation.advertisement.overview.show

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import rmc.frontend.R
import rmc.frontend.plugins.navigation.Screen
import rmc.frontend.presentation.advertisement.overview.general.uistates.AdvertisementUiState
import rmc.frontend.presentation.framework.components.button.RmcPrimaryButton
import rmc.frontend.presentation.framework.components.RmcScreen
import rmc.frontend.presentation.framework.datetime.formatDate

@Composable
fun ShowAdvertisementContent(
    backStack: NavBackStack<NavKey>,
    advertisement: AdvertisementUiState,
    isLoggedIn: Boolean
) {
    RmcScreen(backStack = backStack) {
        Image(
            painter = painterResource(id = R.drawable.map), // tijdelijk placeholder
            contentDescription = "Map placeholder",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        ) {
            Image(
                painter = painterResource(id = R.drawable.supra), // tijdelijk placeholder
                contentDescription = "Auto afbeelding",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(8.dp)
                    .border(
                        width = 2.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)
                    )
            )

            Spacer(modifier = Modifier.height(16.dp))

            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text(
                    text = "${ advertisement.car.brand} ${advertisement.car.model}",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "€${advertisement.price}",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Beschikbaar van ${formatDate(advertisement.availableFrom)} tot ${formatDate(advertisement.availableUntil)}",
                    color = Color.LightGray,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(24.dp))

                if (isLoggedIn) {
                    RmcPrimaryButton("Selecteer / Reserveer", onClick = { backStack.add(Screen.CreateReservation(advertisement.id))  })
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

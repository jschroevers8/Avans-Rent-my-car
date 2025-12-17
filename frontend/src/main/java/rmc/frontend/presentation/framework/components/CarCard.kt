package rmc.frontend.presentation.framework.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.painterResource
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import rmc.frontend.data.remote.advertisement.AdvertisementResponse
import rmc.frontend.R
import rmc.frontend.plugins.navigation.Screen

@Composable
fun CarCard(ad: AdvertisementResponse, backStack: NavBackStack<NavKey>) {
    Card(
        modifier = Modifier
            .width(182.dp)
            .clickable {
                backStack.add(Screen.ShowAdvertisement(ad.id))
            },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column {
            // Auto afbeelding
            Image(
                painter = painterResource(id = R.drawable.supra), // tijdelijk placeholder
                contentDescription = ad.car.model,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .height(100.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
            )

            // Tekstgedeelte met achtergrondkleur
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF2C2C2C))
                    .padding(8.dp)
            ) {
                // Brand + bouwjaar
                Text(
                    text = "${ad.car.brand} ${ad.car.model} ${ad.car.modelYear}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = Color.White
                )

                Spacer(Modifier.height(4.dp))

                // Prijs per dag
                Text(
                    text = "$${ad.price} / day",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    color = Color.White
                )
            }
        }
    }
}

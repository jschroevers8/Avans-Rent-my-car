package rmc.frontend.presentation.advertisement.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import rmc.frontend.data.remote.advertisement.AdvertisementResponse

@Composable
fun CarCard(ad: AdvertisementResponse) {
    Card(
        modifier =
            Modifier
                .width(220.dp)
                .height(320.dp),
        shape = CardDefaults.shape,
    ) {
        Column {
            Box(
                Modifier
                    .height(160.dp)
                    .fillMaxWidth()
                    .background(Color.Gray),
            )

            Column(Modifier.padding(12.dp)) {
                Text("Car ID: ${ad.carId}", fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text("$${ad.price} / day", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

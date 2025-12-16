package rmc.frontend.presentation.singlecar

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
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
import rmc.frontend.data.remote.advertisement.AdvertisementResponse
import rmc.frontend.presentation.general.BottomNavigationBar
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

// Helper functie om ISO datetime string te formatteren
fun formatDate(dateTimeString: String): String {
    return try {
        val parsed = LocalDateTime.parse(dateTimeString)
        parsed.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"))
    } catch (e: Exception) {
        dateTimeString // fallback: originele string als parsing faalt
    }
}

@Composable
fun SingleCarContent(
    backStack: NavBackStack<NavKey>,
    advertisement: AdvertisementResponse
) {
    Scaffold(
        bottomBar = {
            BottomNavigationBar(backStack = backStack) { selectedScreen ->
                backStack.add(selectedScreen)
            }
        },
        containerColor = Color(0xFF1F1F1F)
    ) { padding ->
        val car = advertisement.car

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1F1F1F))
                .padding(padding)
        ) {
            // Bovenste helft: placeholder image als "map"
            Image(
                painter = painterResource(id = R.drawable.map), // tijdelijk placeholder
                contentDescription = "Map placeholder",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )

            // Onderste helft: foto + info
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                // Foto van de auto met zwarte rand en top-border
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
                        text = "${car.brand} ${car.model}",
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

                    Button(
                        onClick = { /* Reserveer actie */ },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                    ) {
                        Text(
                            text = "Selecteer / Reserveer",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}

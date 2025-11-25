package rmc.frontend.presentation.advertisement.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun BannerCar() {
    Box(
        Modifier
            .padding(horizontal = 16.dp)
            .height(140.dp)
            .fillMaxWidth()
            .background(Color.DarkGray, RoundedCornerShape(16.dp)),
    ) {
        Text(
            "Best Car For Rent Today",
            color = Color.White,
            modifier = Modifier.padding(16.dp),
            fontWeight = FontWeight.Bold,
        )
    }
}

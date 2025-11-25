package rmc.frontend.presentation.advertisement.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun CategoriesRow() {
    val categories = listOf("Hatchback", "Coupe", "SUV", "Sedan")

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
    ) {
        items(categories) { cat ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    Modifier
                        .size(70.dp)
                        .background(Color.White, CircleShape),
                )
                Spacer(Modifier.height(6.dp))
                Text(cat, color = Color.White)
            }
        }
    }
}

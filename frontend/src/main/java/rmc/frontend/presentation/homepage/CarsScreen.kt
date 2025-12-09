package rmc.frontend.presentation.homepage

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import rmc.frontend.presentation.homepage.components.BannerCar
import rmc.frontend.presentation.general.BottomNavigationBar
import rmc.frontend.presentation.homepage.components.CarCard
import rmc.frontend.presentation.homepage.components.CategoriesRow
import rmc.frontend.presentation.homepage.components.FilterChip
import rmc.frontend.ui.cars.CarsViewModel

@Composable
fun CarsScreen(backStack: NavBackStack<NavKey>, viewModel: CarsViewModel = viewModel()) {
    val ads = viewModel.ads
    val loading = viewModel.loading
    val error = viewModel.error

    Scaffold(
        bottomBar = {
            BottomNavigationBar(backStack = backStack) { selectedScreen ->
                backStack.add(selectedScreen)
            }
        },
        containerColor = Color(0xFF1F1F1F)
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Search") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFF2C2C2C),
                    unfocusedContainerColor = Color(0xFF2C2C2C),
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
            )

            // Filters
            Row(
                Modifier.padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                FilterChip("Favorites")
                FilterChip("For you")
                FilterChip("Orders")
            }

            Spacer(Modifier.height(10.dp))
            BannerCar()
            Spacer(Modifier.height(10.dp))
            CategoriesRow()
            Spacer(Modifier.height(10.dp))

            Text(
                "Available Cars",
                color = Color.White,
                modifier = Modifier.padding(start = 16.dp),
                fontWeight = FontWeight.Bold,
            )

            when {
                loading -> {
                    Box(
                        Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) { CircularProgressIndicator() }
                }

                error != null -> {
                    Text(
                        "Error: $error",
                        color = Color.Red,
                        modifier = Modifier.padding(16.dp),
                    )
                }

                else -> {
                    LazyRow(
                        Modifier.padding(top = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp),
                    ) {
                        items(ads) { ad ->
                            CarCard(ad)
                        }
                    }
                }
            }
        }
    }
}

package rmc.frontend.presentation.homepage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import rmc.frontend.presentation.homepage.components.BannerCar
import rmc.frontend.presentation.general.BottomNavigationBar
import rmc.frontend.presentation.homepage.components.CarCard
import rmc.frontend.presentation.homepage.components.CategoriesRow
import rmc.frontend.presentation.homepage.components.FilterChip
import rmc.frontend.ui.cars.HomepageViewModel

@Composable
fun HomePageScreen(backStack: NavBackStack<NavKey>, viewModel: HomepageViewModel = viewModel()) {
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
                .background(Color(0xFF1F1F1F))
        ) {
            Spacer(Modifier.height(20.dp))

            // Search bar
            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Search") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFF2C2C2C),
                    unfocusedContainerColor = Color(0xFF2C2C2C),
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            )

            // Filters
            Row(
                Modifier.padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FilterChip("Favorites")
                FilterChip("For you")
                FilterChip("Orders")
            }

            Spacer(Modifier.height(10.dp))

            BannerCar()

            Spacer(Modifier.height(10.dp))

            CategoriesRow()

            Spacer(Modifier.height(30.dp))

            Text(
                "Available Cars",
                color = Color.White,
                fontSize = 16.sp,
                modifier = Modifier.padding(start = 16.dp),
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(10.dp))

            when {
                loading -> {
                    Box(
                        Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                error != null -> {
                    Text(
                        "Error: $error",
                        color = Color.Red,
                        modifier = Modifier.padding(16.dp)
                    )
                }

                else -> {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2), // 2 auto’s per rij
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        content = {
                            items(ads) { ad ->
                                CarCard(ad)
                            }
                        }
                    )
                }
            }
        }
    }
}

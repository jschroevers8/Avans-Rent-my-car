package rmc.frontend.presentation.createadvertisement

import android.app.DatePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import rmc.frontend.presentation.general.BottomNavigationBar
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateAdvertisementScreen(
    backStack: NavBackStack<NavKey>,
    viewModel: CreateAdvertisementViewModel = viewModel(),
    onAdvertisementCreated: () -> Unit
) {
    val state = viewModel.uiState.value
    val context = LocalContext.current

    val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    val calendarFrom = Calendar.getInstance()
    val calendarUntil = Calendar.getInstance()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(backStack = backStack) { screen -> backStack.add(screen) }
        },
        containerColor = Color(0xFF1F1F1F)
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Create Advertisement",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(24.dp))

            // --- Car select (empty) ---
            var carExpanded by remember { mutableStateOf(false) }
            var carWidth by remember { mutableStateOf(0) }
            Box {
                TextField(
                    value = state.carId,
                    onValueChange = {},
                    readOnly = true,
                    placeholder = { Text("Select car", color = Color.Gray, textAlign = TextAlign.Start) },
                    trailingIcon = {
                        IconButton(onClick = { carExpanded = true }) {
                            Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = Color.White)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp)
                        .onGloballyPositioned { carWidth = it.size.width },
                    shape = RoundedCornerShape(14.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFF2C2C2C),
                        unfocusedContainerColor = Color(0xFF2C2C2C),
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        cursorColor = Color.White,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedPlaceholderColor = Color.Gray,
                        unfocusedPlaceholderColor = Color.Gray
                    )
                )

                DropdownMenu(
                    expanded = carExpanded,
                    onDismissRequest = { carExpanded = false },
                    modifier = Modifier
                        .width(with(LocalDensity.current) { carWidth.toDp() })
                        .background(Color(0xFF2C2C2C))
                ) {
                    // Empty for now
                }
            }

            Spacer(Modifier.height(16.dp))

            // --- Address select (empty) ---
            var addressExpanded by remember { mutableStateOf(false) }
            var addressWidth by remember { mutableStateOf(0) }
            Box {
                TextField(
                    value = state.addressId,
                    onValueChange = {},
                    readOnly = true,
                    placeholder = { Text("Select address", color = Color.Gray, textAlign = TextAlign.Start) },
                    trailingIcon = {
                        IconButton(onClick = { addressExpanded = true }) {
                            Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = Color.White)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp)
                        .onGloballyPositioned { addressWidth = it.size.width },
                    shape = RoundedCornerShape(14.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFF2C2C2C),
                        unfocusedContainerColor = Color(0xFF2C2C2C),
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        cursorColor = Color.White,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedPlaceholderColor = Color.Gray,
                        unfocusedPlaceholderColor = Color.Gray
                    )
                )

                DropdownMenu(
                    expanded = addressExpanded,
                    onDismissRequest = { addressExpanded = false },
                    modifier = Modifier
                        .width(with(LocalDensity.current) { addressWidth.toDp() })
                        .background(Color(0xFF2C2C2C))
                ) {
                    // Empty for now
                }
            }

            Spacer(Modifier.height(16.dp))

            // --- Available From ---
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp)
                    .background(Color(0xFF2C2C2C), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.CenterStart
            ) {
                TextButton(
                    onClick = {
                        DatePickerDialog(
                            context,
                            { _, year, month, dayOfMonth ->
                                calendarFrom.set(year, month, dayOfMonth)
                                val dateString = sdf.format(calendarFrom.time)
                                viewModel.onAvailableFromChanged(dateString)
                            },
                            calendarFrom.get(Calendar.YEAR),
                            calendarFrom.get(Calendar.MONTH),
                            calendarFrom.get(Calendar.DAY_OF_MONTH)
                        ).show()
                    },
                    modifier = Modifier.fillMaxSize()
                ) {
                    Text(
                        text = if (state.availableFrom.isNotEmpty()) "From: ${state.availableFrom}" else "Select Available From",
                        color = if (state.availableFrom.isNotEmpty()) Color.White else Color.Gray,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // --- Available Until ---
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp)
                    .background(Color(0xFF2C2C2C), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.CenterStart
            ) {
                TextButton(
                    onClick = {
                        DatePickerDialog(
                            context,
                            { _, year, month, dayOfMonth ->
                                calendarUntil.set(year, month, dayOfMonth)
                                val dateString = sdf.format(calendarUntil.time)
                                viewModel.onAvailableUntilChanged(dateString)
                            },
                            calendarUntil.get(Calendar.YEAR),
                            calendarUntil.get(Calendar.MONTH),
                            calendarUntil.get(Calendar.DAY_OF_MONTH)
                        ).show()
                    },
                    modifier = Modifier.fillMaxSize()
                ) {
                    Text(
                        text = if (state.availableUntil.isNotEmpty()) "Until: ${state.availableUntil}" else "Select Available Until",
                        color = if (state.availableUntil.isNotEmpty()) Color.White else Color.Gray,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // --- Price ---
            TextField(
                value = state.price,
                onValueChange = viewModel::onPriceChanged,
                placeholder = { Text("Price", color = Color.Gray) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(14.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFF2C2C2C),
                    unfocusedContainerColor = Color(0xFF2C2C2C),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = Color.White,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedPlaceholderColor = Color.Gray,
                    unfocusedPlaceholderColor = Color.Gray
                )
            )

            Spacer(Modifier.height(32.dp))

            // --- Create Button ---
            Button(
                onClick = {
                    viewModel.createAdvertisement()
                    onAdvertisementCreated()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
            ) {
                Text("Create Advertisement", color = Color.White, fontSize = 18.sp)
            }
        }
    }
}

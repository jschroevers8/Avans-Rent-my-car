package rmc.frontend.presentation.createcar

import android.Manifest
import android.net.Uri
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import coil.compose.AsyncImage
import rmc.frontend.data.remote.car.BodyType
import rmc.frontend.data.remote.car.FuelType
import rmc.frontend.domain.entities.CarImageEntity
import rmc.frontend.presentation.general.BottomNavigationBar
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateCarScreen(
    backStack: NavBackStack<NavKey>,
    viewModel: CreateCarViewModel = viewModel(),
    onCarCreated: () -> Unit
) {
    val state = viewModel.uiState.value
    val context = LocalContext.current

    // --- File picker launcher ---
    val filePickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            Log.d("CreateCarScreen", "Picked file URI: $it")
            viewModel.addCarImage(CarImageEntity(carId = 0, image = it.toString(), weight = 0))
        }
    }

    // --- Camera launcher ---
    var cameraUri by remember { mutableStateOf<Uri?>(null) }
    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            cameraUri?.let {
                Log.d("CreateCarScreen", "Captured camera URI: $it")
                viewModel.addCarImage(CarImageEntity(carId = 0, image = it.toString(), weight = 0))
            }
        } else {
            Log.d("CreateCarScreen", "Camera capture canceled or failed")
        }
    }

    // --- Permission launcher ---
    var hasCameraPermission by remember { mutableStateOf(false) }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasCameraPermission = granted
        if (!granted) {
            Log.d("CreateCarScreen", "Camera permission denied")
        }
    }

    // Vraag permissie bij start
    LaunchedEffect(Unit) {
        permissionLauncher.launch(Manifest.permission.CAMERA)
    }

    fun createImageUri(): Uri {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())
        val file = File(context.cacheDir, "JPEG_$timestamp.jpg")
        return FileProvider.getUriForFile(context, context.packageName + ".fileprovider", file)
    }

    Scaffold(
        bottomBar = {
            BottomNavigationBar(backStack = backStack) { selectedScreen ->
                backStack.add(selectedScreen)
            }
        },
        containerColor = Color(0xFF1F1F1F)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Add a New Car", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 24.sp)
            Spacer(Modifier.height(24.dp))

            // --- Inputs ---
            CarInput(state.brand, "Brand", viewModel::onBrandChanged)
            Spacer(Modifier.height(16.dp))
            CarInput(state.model, "Model", viewModel::onModelChanged)
            Spacer(Modifier.height(16.dp))
            CarInput(state.modelYear, "Model Year", viewModel::onModelYearChanged)
            Spacer(Modifier.height(16.dp))
            CarInput(state.licensePlate, "License Plate", viewModel::onLicensePlateChanged)
            Spacer(Modifier.height(16.dp))
            CarInput(state.mileage, "Mileage", viewModel::onMileageChanged)
            Spacer(Modifier.height(20.dp))

            // --- Dropdowns ---
            DropdownSelector("Fuel Type", FuelType.values().toList(), state.fuelType, viewModel::onFuelChanged)
            Spacer(Modifier.height(16.dp))
            DropdownSelector("Body Type", BodyType.values().toList(), state.bodyType, viewModel::onBodyChanged)
            Spacer(Modifier.height(20.dp))

            // --- Photo buttons (grijs) ---
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(
                    onClick = { filePickerLauncher.launch("image/*") },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2C2C2C)),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(55.dp)
                ) {
                    Text("Upload Photo", color = Color.White)
                }

                Button(
                    onClick = {
                        if (hasCameraPermission) {
                            cameraUri = createImageUri()
                            cameraUri?.let { cameraLauncher.launch(it) }
                        } else {
                            permissionLauncher.launch(Manifest.permission.CAMERA)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2C2C2C)),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(55.dp)
                ) {
                    Text("Take Photo", color = Color.White)
                }
            }

            Spacer(Modifier.height(16.dp))

            // --- Photo preview ---
            if (viewModel.carImages.isNotEmpty()) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(viewModel.carImages.sortedBy { it.weight }) { image ->
                        AsyncImage(
                            model = image.image,
                            contentDescription = null,
                            modifier = Modifier
                                .size(100.dp)
                                .background(Color.DarkGray, RoundedCornerShape(8.dp))
                        )
                    }
                }
            }

            Spacer(Modifier.height(32.dp))

            // --- Submit button ---
            Button(
                onClick = {
                    viewModel.createCar()
                    onCarCreated()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
            ) {
                Text("Create Car", color = Color.White, fontSize = 20.sp)
            }
        }
    }
}

// --- TextField helper ---
@Composable
private fun CarInput(value: String, placeholder: String, onValueChange: (String) -> Unit) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = Color.Gray) },
        singleLine = true,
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
        ),
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp)
    )
}

// --- Dropdown helper ---
@Composable
fun <T> DropdownSelector(label: String, options: List<T>, selected: T, onSelect: (T) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    var textFieldWidth by remember { mutableStateOf(0) }

    Box {
        TextField(
            value = selected.toString(),
            onValueChange = {},
            readOnly = true,
            placeholder = { Text(label, color = Color.Gray) },
            trailingIcon = {
                IconButton(onClick = { expanded = true }) {
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = Color.White)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
                .onGloballyPositioned { coordinates -> textFieldWidth = coordinates.size.width },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFF2C2C2C),
                unfocusedContainerColor = Color(0xFF2C2C2C),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                focusedPlaceholderColor = Color.Gray,
                unfocusedPlaceholderColor = Color.Gray
            ),
            shape = RoundedCornerShape(14.dp)
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .width(with(LocalDensity.current) { textFieldWidth.toDp() })
                .background(Color(0xFF2C2C2C))
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option.toString(), color = Color.White) },
                    onClick = {
                        onSelect(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

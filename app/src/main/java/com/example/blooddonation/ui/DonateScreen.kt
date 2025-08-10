@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.blooddonation.ui

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.blooddonation.utils.getLastKnownOrFreshLocation
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import com.google.maps.android.PolyUtil
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.tasks.await
import kotlin.coroutines.resume
import java.net.URL
import androidx.core.content.ContextCompat
import com.example.blooddonation.R
import androidx.navigation.NavController


@Composable
fun DonateScreen(navController: NavController, userName: String) {
    val context = LocalContext.current

    var showFilterDialog by remember { mutableStateOf(false) }
    var showSettingsDialog by remember { mutableStateOf(false) }
    var availability by remember { mutableStateOf(true) }
    var language by remember { mutableStateOf("English") }
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf(0) }
    var userLocation by remember { mutableStateOf<LatLng?>(null) }

    val calendar = remember { java.util.Calendar.getInstance() }
    var selectedDate by remember { mutableStateOf("") }

    val defaultLocation = LatLng(19.0760, 72.8777)

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPositionState().position
    }

    // Get location when launched
    LaunchedEffect(Unit) {
        val loc = getLastKnownOrFreshLocation(context)
        if (loc != null) {
            Toast.makeText(context, "Location found: ${loc.latitude}, ${loc.longitude}", Toast.LENGTH_SHORT).show()
            userLocation = loc
        } else {
            Toast.makeText(context, "Location not found", Toast.LENGTH_SHORT).show()
        }
    }

    // Update camera when userLocation changes
    LaunchedEffect(userLocation) {
        userLocation?.let {
            cameraPositionState.move(CameraUpdateFactory.newLatLngZoom(it, 12f))
        }
    }

    val hospitals = listOf(
        " District Civil Hospital, Sangli" to LatLng(16.852548, 74.574758),
        "Miraj Government Medical College & Hospital (MGMC&H)" to LatLng(16.837016, 74.647408),
        "Primary Health Centre (PHC), Sangli" to LatLng(16.8631, 74.5762),
        "Rural Hospital, Tasgaon" to LatLng(17.0300, 74.6000),
        "Sanjeevan Hospital, Sangli" to LatLng(16.8542, 74.5658),
        "Chougule Hospital, Miraj" to LatLng(16.8302, 74.6365),
        "Lokmanya Hospital, Sangli" to LatLng(16.8600, 74.5800),
        "Pandit Hospital, Sangli" to LatLng(16.8605, 74.5750),
        "Sahyadri Super Speciality Hospital, Sangli" to LatLng(16.8540, 74.5660),
        "Ashwini Hospital, Miraj" to LatLng(16.8300, 74.6400),
        "Kiran Hospital, Sangli" to LatLng(16.8700, 74.5700),
        "Sai Hospital, Sangli" to LatLng(16.8500, 74.5800),
        "Shree Hospital, Sangli" to LatLng(16.8550, 74.5750),
        "Sushrut Hospital, Sangli" to LatLng(16.8650, 74.5850),
        "Vedant Hospital, Miraj" to LatLng(16.8320, 74.6350),
        "Kamalnayan Bajaj Hospital, Vita" to LatLng(17.2710, 74.5370),
        "Shri Chhatrapati Shivaji Maharaj Hospital, Kavathe-Mahankal" to LatLng(16.9500, 74.7000)
    )
    var selectedHospital by remember { mutableStateOf<Pair<String, LatLng>?>(null) }
    var expanded by remember { mutableStateOf(false) }
    var routeDistance by remember { mutableStateOf("") }
    var routeDuration by remember { mutableStateOf("") }
    var decodedRoutePoints by remember { mutableStateOf<List<LatLng>>(emptyList()) }
    // Get the API key from strings.xml
    val apiKey = context.getString(R.string.my_name_api_key)

    // Fetch route when both locations are set
    LaunchedEffect(userLocation, selectedHospital) {
        if (userLocation != null && selectedHospital != null) {
            try {
                val (points, info) = getRoutePoints(userLocation!!, selectedHospital!!.second, apiKey ?: "")
                decodedRoutePoints = points
                routeDistance = info.first
                routeDuration = info.second
            } catch (e: Exception) {
                Toast.makeText(context, e.message ?: "Route error", Toast.LENGTH_SHORT).show()
                decodedRoutePoints = emptyList()
                routeDistance = ""
                routeDuration = ""
            }
        }
    }

    Scaffold(
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // HEADER
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFD32F2F))
                    .padding(bottom = 8.dp)
            ) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        userName,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                    Row {
                        IconButton(onClick = {
                            DatePickerDialog(
                                context,
                                { _, year, month, day ->
                                    selectedDate = "$day/${month + 1}/$year"
                                },
                                calendar.get(java.util.Calendar.YEAR),
                                calendar.get(java.util.Calendar.MONTH),
                                calendar.get(java.util.Calendar.DAY_OF_MONTH)
                            ).show()
                        }) {
                            Icon(Icons.Default.CalendarToday, contentDescription = null, tint = Color.White)
                        }
                        IconButton(onClick = { showSettingsDialog = true }) {
                            Icon(Icons.Default.Settings, contentDescription = null, tint = Color.White)
                        }
                        IconButton(onClick = { /* Notifications */ }) {
                            Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.White)
                        }
                    }
                }

                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(48.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Search, contentDescription = null, tint = Color.White)
                    Spacer(Modifier.width(8.dp))
                    TextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = {
                            Text("Search Location", color = Color.DarkGray.copy(alpha = 0.7f))
                        },
                        colors = TextFieldDefaults.textFieldColors(
                            containerColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            if (selectedDate.isNotEmpty()) {
                Text("Selected date: $selectedDate", Modifier.padding(8.dp))
            }

            Spacer(Modifier.height(8.dp))

            // Hospital selection dropdown with 'Create Donate' button beside it
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { expanded = true },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(selectedHospital?.first ?: "Select Hospital")
                }
                Button(
                    onClick = {
                        navController.navigate("create_donate")
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Create Donate")
                }
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                hospitals.forEach { hospital ->
                    DropdownMenuItem(
                        text = { Text(hospital.first) },
                        onClick = {
                            selectedHospital = hospital
                            expanded = false
                        }
                    )
                }
            }

            Box(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                GoogleMap(
                    modifier = Modifier.fillMaxSize(),
                    cameraPositionState = cameraPositionState,
                    properties = MapProperties(
                        isMyLocationEnabled = true,
                        mapType = MapType.NORMAL
                    )
                ) {
                    val position = userLocation ?: defaultLocation
                    Marker(
                        state = MarkerState(position = position),
                        title = "Your location"
                    )
                    selectedHospital?.let {
                        Marker(
                            state = MarkerState(position = it.second),
                            title = it.first
                        )
                    }
                    if (decodedRoutePoints.isNotEmpty()) {
                        Polyline(
                            points = decodedRoutePoints,
                            color = Color.Blue,
                            width = 5f
                        )
                    }
                }
                // Floating info card overlay
                if (routeDistance.isNotEmpty() && routeDuration.isNotEmpty()) {
                    Card(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .padding(top = 16.dp)
                            .shadow(8.dp, RoundedCornerShape(16.dp)),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)
                        ) {
                            Icon(Icons.Default.DirectionsCar, contentDescription = null, tint = Color(0xFF1976D2))
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "$routeDuration  •  $routeDistance",
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color.Black,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        if (showFilterDialog) {
            FilterDialog(onDismiss = { showFilterDialog = false })
        }

        if (showSettingsDialog) {
            AlertDialog(
                onDismissRequest = { showSettingsDialog = false },
                title = null,
                text = {
                    Column(
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Availability", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
                            Switch(
                                checked = availability,
                                onCheckedChange = { availability = it }
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Language", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
                            var langExpanded by remember { mutableStateOf(false) }
                            Box {
                                OutlinedButton(
                                    onClick = { langExpanded = true },
                                    modifier = Modifier.height(36.dp)
                                ) {
                                    Text(language)
                                    Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                                }
                                DropdownMenu(
                                    expanded = langExpanded,
                                    onDismissRequest = { langExpanded = false }
                                ) {
                                    listOf("English", "Hindi", "Marathi").forEach { lang ->
                                        DropdownMenuItem(
                                            text = { Text(lang) },
                                            onClick = {
                                                language = lang
                                                langExpanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        }
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = { /* handle logout */ },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Logout", color = Color.White)
                        }
                    }
                },
                confirmButton = {},
                dismissButton = {}
            )
        }
    }
}

@Composable
fun FilterDialog(onDismiss: () -> Unit) {
    // same as your version — no changes needed
}

@Composable
fun SettingsDialog(
    availability: Boolean,
    language: String,
    onAvailabilityChange: (Boolean) -> Unit,
    onDismiss: () -> Unit
) {
    // same as your version — no changes needed
}

suspend fun getRoutePoints(
    origin: LatLng,
    destination: LatLng,
    apiKey: String
): Pair<List<LatLng>, Pair<String, String>> {
    val urlString = "https://maps.googleapis.com/maps/api/directions/json?" +
            "origin=${origin.latitude},${origin.longitude}" +
            "&destination=${destination.latitude},${destination.longitude}" +
            "&key=$apiKey"

    val response = withContext(Dispatchers.IO) {
        URL(urlString).readText()
    }

    val json = JSONObject(response)
    if (json.has("error_message")) {
        throw Exception("Directions API error: ${json.getString("error_message")}")
    }
    val routes = json.getJSONArray("routes")
    if (routes.length() == 0) {
        throw Exception("No routes found")
    }
    val overviewPolyline = routes.getJSONObject(0)
        .getJSONObject("overview_polyline")
        .getString("points")
    val legs = routes.getJSONObject(0).getJSONArray("legs").getJSONObject(0)
    val distance = legs.getJSONObject("distance").getString("text")
    val duration = legs.getJSONObject("duration").getString("text")

    val decodedPoints = decodePolyline(overviewPolyline)
    return decodedPoints to (distance to duration)
}

fun decodePolyline(encoded: String): List<LatLng> {
    val poly = ArrayList<LatLng>()
    var index = 0
    val len = encoded.length
    var lat = 0
    var lng = 0

    while (index < len) {
        var b: Int
        var shift = 0
        var result = 0
        do {
            b = encoded[index++].code - 63
            result = result or ((b and 0x1f) shl shift)
            shift += 5
        } while (b >= 0x20)
        val dlat = if ((result and 1) != 0) (result shr 1).inv() else (result shr 1)
        lat += dlat

        shift = 0
        result = 0
        do {
            b = encoded[index++].code - 63
            result = result or ((b and 0x1f) shl shift)
            shift += 5
        } while (b >= 0x20)
        val dlng = if ((result and 1) != 0) (result shr 1).inv() else (result shr 1)
        lng += dlng

        val latLng = LatLng(lat / 1E5, lng / 1E5)
        poly.add(latLng)
    }

    return poly
}

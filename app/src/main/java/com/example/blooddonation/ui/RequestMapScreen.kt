package com.example.blooddonation.ui

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import com.example.blooddonation.models.Hospital
import com.example.blooddonation.models.Request


@Composable
fun RequestMapScreen() {
    var latestRequest by remember { mutableStateOf<Request?>(null) }
    var patientName by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var bloodGroup by remember { mutableStateOf("") }
    var unitsRequired by remember { mutableStateOf("") }
    var purpose by remember { mutableStateOf("") }
    var needBloodBy by remember { mutableStateOf("") }
    var patientPhoneNumber by remember { mutableStateOf("") }
    var attendeeName by remember { mutableStateOf("") }
    var attendeePhoneNumber by remember { mutableStateOf("") }
    var selectedHospital by remember { mutableStateOf<Hospital?>(null) }
    var showHospitalDialog by remember { mutableStateOf(false) }
    var userLocation by remember { mutableStateOf<LatLng?>(null) }
    var distanceToHospital by remember { mutableStateOf<Double?>(null) }
    
    // Sample hospitals list
    val hospitals = remember {
        listOf(
            Hospital("1", "City General Hospital", "123 Main St", LatLng(40.7128, -74.0060), "555-0101"),
            Hospital("2", "Memorial Medical Center", "456 Oak Ave", LatLng(40.7589, -73.9851), "555-0102"),
            Hospital("3", "Saint Mary's Hospital", "789 Pine St", LatLng(40.7505, -73.9934), "555-0103"),
            Hospital("4", "Regional Medical Center", "321 Elm Dr", LatLng(40.7282, -74.0776), "555-0104"),
            Hospital("5", "Community Health Hospital", "654 Maple Ln", LatLng(40.6782, -73.9442), "555-0105")
        )
    }
    
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Map showing latest request
        if (latestRequest != null && latestRequest?.hospitalLat != null && latestRequest?.hospitalLng != null && latestRequest?.userLat != null && latestRequest?.userLng != null) {
            val hospitalLatLng = LatLng(latestRequest!!.hospitalLat!!,
                latestRequest!!.hospitalLng!!
            )
            val userLatLng = LatLng(latestRequest!!.userLat!!, latestRequest!!.userLng!!)
            val cameraPositionState = rememberCameraPositionState {
                position = com.google.android.gms.maps.model.CameraPosition.fromLatLngZoom(hospitalLatLng, 13f)
            }
            GoogleMap(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                cameraPositionState = cameraPositionState,
                properties = MapProperties(isMyLocationEnabled = true)
            ) {
                Marker(
                    state = MarkerState(position = userLatLng),
                    title = "Your Location"
                )
                Marker(
                    state = MarkerState(position = hospitalLatLng),
                    title = "Hospital"
                )
            }
            Spacer(Modifier.height(16.dp))
        }
        // Request form
        Text("Add New Patient Request", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(
            value = patientName,
            onValueChange = { patientName = it },
            label = { Text("Patient Name") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Age") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = bloodGroup,
            onValueChange = { bloodGroup = it },
            label = { Text("Blood Group") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = unitsRequired,
            onValueChange = { unitsRequired = it },
            label = { Text("Units Required") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = purpose,
            onValueChange = { purpose = it },
            label = { Text("Purpose") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = needBloodBy,
            onValueChange = { needBloodBy = it },
            label = { Text("Need Blood By") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = patientPhoneNumber,
            onValueChange = { patientPhoneNumber = it },
            label = { Text("Patient Phone Number") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = attendeeName,
            onValueChange = { attendeeName = it },
            label = { Text("Attendee Name") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = attendeePhoneNumber,
            onValueChange = { attendeePhoneNumber = it },
            label = { Text("Attendee Phone Number") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        // Hospital selection (simple text for demo)
        OutlinedTextField(
            value = selectedHospital?.name ?: "Select Hospital",
            onValueChange = {},
            readOnly = true,
            label = { Text("Hospital") },
            modifier = Modifier.fillMaxWidth().clickable {
                showHospitalDialog = true
            }
        )
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                if (
                    patientName.isNotBlank() &&
                    age.isNotBlank() &&
                    bloodGroup.isNotBlank() &&
                    unitsRequired.isNotBlank() &&
                    purpose.isNotBlank() &&
                    needBloodBy.isNotBlank() &&
                    patientPhoneNumber.isNotBlank() &&
                    attendeeName.isNotBlank() &&
                    attendeePhoneNumber.isNotBlank() &&
                    selectedHospital != null &&
                    userLocation != null
                ) {
                    val hospitalLatLng = selectedHospital!!.latLng
                    val userLatLng = userLocation!!
                    val request = Request(
                        patientName = patientName,
                        patientAge = age,
                        bloodGroup = bloodGroup,
                        unitsRequired = unitsRequired.toIntOrNull() ?: 0,
                        purpose = purpose,
                        dateTime = needBloodBy,
                        patientPhoneNumber = patientPhoneNumber,
                        attendeeName = attendeeName,
                        attendeePhoneNumber = attendeePhoneNumber,
                        hospitalName = selectedHospital!!.name,
                        hospitalAddress = selectedHospital!!.address,
                        hospitalLat = hospitalLatLng.latitude,
                        hospitalLng = hospitalLatLng.longitude,
                        userLat = userLatLng.latitude,
                        userLng = userLatLng.longitude,
                        distanceToHospital = distanceToHospital
                    )
                    RequestHistory.requests.add(request)
                    latestRequest = request
                    Toast.makeText(context, "Request added!", Toast.LENGTH_SHORT).show()
                    // Reset form
                    patientName = ""
                    age = ""
                    bloodGroup = ""
                    unitsRequired = ""
                    purpose = ""
                    needBloodBy = ""
                    patientPhoneNumber = ""
                    attendeeName = ""
                    attendeePhoneNumber = ""
                    selectedHospital = null
                    userLocation = null
                    distanceToHospital = null
                } else {
                    Toast.makeText(context, "Please fill all fields and select a hospital.", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
        ) {
            Text("Submit Request", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
    
    // Hospital Selection Dialog
    if (showHospitalDialog) {
        AlertDialog(
            onDismissRequest = { showHospitalDialog = false },
            title = { Text("Select Hospital") },
            text = {
                LazyColumn {
                    items(hospitals) { hospital ->
                        TextButton(
                            onClick = {
                                selectedHospital = hospital
                                showHospitalDialog = false
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = hospital.name,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Start
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showHospitalDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
} 
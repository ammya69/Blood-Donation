package com.example.blooddonation.ui

import android.app.DatePickerDialog
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.android.gms.maps.model.LatLng
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateDonateScreen(
    navController: NavController,
    onNavigateBack: () -> Unit,
    onSubmitDonation: (Donation) -> Unit
) {
    var donorName by remember { mutableStateOf("") }
    var bloodGroup by remember { mutableStateOf("") }
    var units by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var selectedHospital by remember { mutableStateOf<Pair<String, LatLng>?>(null) }
    var userLocation by remember { mutableStateOf<LatLng?>(null) }
    var showDatePicker by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val calendar = Calendar.getInstance()
    val hospitalList = listOf(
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
    var expanded by remember { mutableStateOf(false) }
    val bloodGroups = listOf("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Donate Blood", fontWeight = FontWeight.Bold, fontSize = 18.sp) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(
                value = donorName,
                onValueChange = { donorName = it },
                label = { Text("Donor Name") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(16.dp))
            // Blood group dropdown
            var showBloodGroupMenu by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                expanded = showBloodGroupMenu,
                onExpandedChange = { showBloodGroupMenu = it }
            ) {
                OutlinedTextField(
                    value = bloodGroup,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Blood Group") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showBloodGroupMenu) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = showBloodGroupMenu,
                    onDismissRequest = { showBloodGroupMenu = false }
                ) {
                    bloodGroups.forEach { group ->
                        DropdownMenuItem(
                            text = { Text(group) },
                            onClick = {
                                bloodGroup = group
                                showBloodGroupMenu = false
                            }
                        )
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(
                value = units,
                onValueChange = { units = it.filter { c -> c.isDigit() } },
                label = { Text("Units to Donate") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(16.dp))
            // Date with calendar picker and icon
            OutlinedTextField(
                value = date,
                onValueChange = {},
                readOnly = true,
                label = { Text("Date") },
                trailingIcon = {
                    IconButton(onClick = { showDatePicker = true }) {
                        Icon(Icons.Default.DateRange, contentDescription = "Select Date")
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showDatePicker = true }
            )
            if (showDatePicker) {
                LaunchedEffect(showDatePicker) {
                    DatePickerDialog(
                        context,
                        { _, year, month, dayOfMonth ->
                            date = String.format("%04d-%02d-%02d", year, month + 1, dayOfMonth)
                            showDatePicker = false
                        },
                        calendar.get(Calendar.YEAR),
                        calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH)
                    ).show()
                }
            }
            Spacer(Modifier.height(16.dp))
            // Hospital dropdown with list and menu icon
            Box {
                OutlinedTextField(
                    value = selectedHospital?.first ?: "Select Hospital",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Hospital") },
                    trailingIcon = {
                        IconButton(onClick = { expanded = true }) {
                            Icon(Icons.Default.ArrowDropDown, contentDescription = "Show Hospital List")
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { expanded = true }
                )
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    hospitalList.forEach { hospital ->
                        DropdownMenuItem(
                            text = { Text(hospital.first) },
                            onClick = {
                                selectedHospital = hospital
                                expanded = false
                            }
                        )
                    }
                }
            }
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = {
                    // Get user location (simulate for now)
                    val loc = selectedHospital?.second // For demo, use hospital as user location if not available
                    userLocation = userLocation ?: loc
                    if (donorName.isNotEmpty() && bloodGroup.isNotEmpty() && units.isNotEmpty() && date.isNotEmpty() && selectedHospital != null && userLocation != null) {
                        val donation = Donation(
                            donorName = donorName,
                            bloodGroup = bloodGroup,
                            units = units.toIntOrNull() ?: 1,
                            date = date,
                            hospitalName = selectedHospital!!.first,
                            hospitalLat = selectedHospital!!.second.latitude,
                            hospitalLng = selectedHospital!!.second.longitude,
                            userLat = userLocation!!.latitude,
                            userLng = userLocation!!.longitude
                        )
                        DonationHistory.donations.add(donation)
                        Toast.makeText(context, "Donation recorded!", Toast.LENGTH_SHORT).show()
                        onSubmitDonation(donation)
                        navController.navigate("donate") {
                            popUpTo("donate") { inclusive = false }
                            launchSingleTop = true
                        }
                    } else {
                        Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
            ) {
                Text("Submit Donation", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
} 
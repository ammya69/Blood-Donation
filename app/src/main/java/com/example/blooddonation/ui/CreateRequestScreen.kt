@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.blooddonation.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.blooddonation.models.Request
import java.text.SimpleDateFormat
import java.util.*
import androidx.compose.ui.platform.LocalContext
import android.widget.Toast
import com.google.android.gms.maps.model.LatLng
import android.location.Location
import kotlinx.coroutines.launch
import com.example.blooddonation.ui.RequestHistory
import androidx.compose.material.icons.filled.Menu
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import androidx.navigation.NavController
import com.example.blooddonation.models.Hospital
import com.example.blooddonation.models.HospitalType
import com.example.blooddonation.utils.getLastKnownOrFreshLocation

val hospitalList = listOf(
    Hospital(
        id = "1", 
        name = "District Civil Hospital, Sangli", 
        address = "Near Gandhi Chowk, Sangli", 
        latLng = LatLng(16.852544, 74.574742)
    ),
    Hospital(
        id = "2", 
        name = "Miraj Government Medical College & Hospital (MGMC&H)", 
        address = "Wanlesswadi, Miraj", 
        latLng = LatLng(16.837022, 74.647402)
    ),
    Hospital(
        id = "3", 
        name = "Primary Health Centre (PHC), Sangli", 
        address = "Vishrambag, Sangli", 
        latLng = LatLng(16.919512, 74.612145)
    ),
    Hospital(
        id = "4", 
        name = "Rural Hospital, Tasgaon", 
        address = "Tasgaon", 
        latLng = LatLng(17.026752, 74.616525)
    ),
    Hospital(
        id = "5", 
        name = "Sanjeevan Hospital, Sangli", 
        address = "Near Railway Station, Sangli", 
        latLng = LatLng(16.856875, 74.579835)
    ),
    Hospital(
        id = "6", 
        name = "Dr Shital Chougule Hospital", 
        address = "Civil Hospital Road, Sangli", 
        latLng = LatLng(16.855130, 74.573805)
    ),
    Hospital(
        id = "7", 
        name = "Lokmanya Hospital, Kolhapur", 
        address = "Mali Colony Kolhapur", 
        latLng = LatLng(16.698319, 74.246765)
    ),
    Hospital(
        id = "8", 
        name = "Pandit Hospital, Tasgaon", 
        address = "Varache Galli, Tasgaon", 
        latLng = LatLng(17.035149, 74.596741)
    ),
    Hospital(
        id = "9", 
        name = "Sahyadri Super Speciality Hospital, Sangli", 
        address = "Opposite Railway Station, Sangli", 
        latLng = LatLng(16.854438, 74.563680)
    ),
    Hospital(
        id = "10", 
        name = "Ashwini Hospital, Sangli", 
        address = "Near Mahalaxmi Mandir", 
        latLng = LatLng(16.847033, 74.595780)
    ),
    Hospital(
        id = "11", 
        name = "Kiran Hospital, Sangli", 
        address = "Near Gokul Nagar, Sangli", 
        latLng = LatLng(16.861557, 74.554012)
    ),
    Hospital(
        id = "12", 
        name = "Sai Hospital, Sangli", 
        address = "Shivaji Nagar, Sangli", 
        latLng = LatLng(16.842319, 74.617996)
    ),
    Hospital(
        id = "13", 
        name = "Shree Hospital, Sangli", 
        address = "Near Radhika Talkies, Sangli", 
        latLng = LatLng(16.847432, 74.573914)
    ),
    Hospital(
        id = "14", 
        name = "Sushrut Hospital, Sangli", 
        address = "Near KBP College, Sangli", 
        latLng = LatLng(16.848495, 74.573775)
    ),
    Hospital(
        id = "15", 
        name = "Vedant Hospital, Miraj", 
        address = "Station Road, Miraj", 
        latLng = LatLng(16.770770, 74.553243)
    ),
    Hospital(
        id = "16", 
        name = "Kamalnayan Bajaj Hospital, Vita", 
        address = "Vita, Maharashtra", 
        latLng = LatLng(17.271633, 74.314748)
    ),
    Hospital(
        id = "17", 
        name = "NewLife ICU", 
        address = "Sangli", 
        latLng = LatLng(16.849140, 74.591496)
    )
)

val bloodGroups = listOf("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")
val ageOptions = (1..100).map { it.toString() }

@Composable
fun CreateRequestScreen(
    navController: NavController,
    onNavigateBack: () -> Unit,
    onSubmitRequest: (Request) -> Unit
) {
    var patientName by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var bloodGroup by remember { mutableStateOf("") }
    var unitsRequired by remember { mutableStateOf("") }
    var purpose by remember { mutableStateOf("") }
    var needBloodBy by remember { mutableStateOf("") }
    var patientPhoneNumber by remember { mutableStateOf("") }
    var attendeeName by remember { mutableStateOf("") }
    var attendeePhoneNumber by remember { mutableStateOf("") }
    
    var showDatePicker by remember { mutableStateOf(false) }
    var showAgeDropdown by remember { mutableStateOf(false) }
    var selectedHospital by remember { mutableStateOf<Hospital?>(null) }
    var userLocation by remember { mutableStateOf<LatLng?>(null) }
    var distanceToHospital by remember { mutableStateOf<Double?>(null) }
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    
    var searchQuery by remember { mutableStateOf("") }
    var showHospitalList by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Request Blood Donation",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = Color.Black
                )
            )
        },
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(16.dp))
            
            // Description text
            Text(
                "Please fill out the form below to request blood. Your information will help us connect you with the right donors quickly and efficiently.",
                color = Color.Gray,
                fontSize = 14.sp,
                modifier = Modifier.padding(bottom = 24.dp)
            )
            
            // Patient Name
            FormField(
                label = "Patient Name",
                value = patientName,
                onValueChange = { patientName = it },
                placeholder = "Enter Patient Name",
                isError = patientName.isEmpty(),
                errorMessage = "Name is required"
            )
            
            Spacer(Modifier.height(16.dp))
            
            // Age Dropdown
            Column {
                Text(
                    "Age",
                    fontWeight = FontWeight.Medium,
                    fontSize = 16.sp,
                    color = Color.Black
                )
                Spacer(Modifier.height(8.dp))
                ExposedDropdownMenuBox(
                    expanded = showAgeDropdown,
                    onExpandedChange = { showAgeDropdown = it }
                ) {
                    OutlinedTextField(
                        value = age,
                        onValueChange = {},
                        readOnly = true,
                        placeholder = { Text("Select Age") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showAgeDropdown) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = if (age.isEmpty()) Color.Red else Color(0xFFD32F2F),
                            unfocusedBorderColor = if (age.isEmpty()) Color.Red else Color.Gray
                        )
                    )
                    ExposedDropdownMenu(
                        expanded = showAgeDropdown,
                        onDismissRequest = { showAgeDropdown = false }
                    ) {
                        ageOptions.forEach { ageOption ->
                            DropdownMenuItem(
                                text = { Text(ageOption) },
                                onClick = {
                                    age = ageOption
                                    showAgeDropdown = false
                                }
                            )
                        }
                    }
                }
                if (age.isEmpty()) {
                    Text(
                        "Please select an age",
                        color = Color.Red,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
            
            Spacer(Modifier.height(16.dp))
            
            // Blood Type
            Column {
                Text(
                    "Blood Type",
                    fontWeight = FontWeight.Medium,
                    fontSize = 16.sp,
                    color = Color.Black
                )
                Spacer(Modifier.height(8.dp))
                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.height(80.dp)
                ) {
                    itemsIndexed(bloodGroups) { index, group ->
                        val isSelected = bloodGroup == group
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(32.dp)
                                .clickable { bloodGroup = group },
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) Color(0xFFD32F2F) else Color.White
                            ),
                            border = BorderStroke(
                                1.dp,
                                if (isSelected) Color(0xFFD32F2F) else Color.Gray
                            )
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    group,
                                    color = if (isSelected) Color.White else Color.Black,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
            
            Spacer(Modifier.height(16.dp))
            
            // Units Required
            FormField(
                label = "Units Required From Donors",
                value = unitsRequired,
                onValueChange = { unitsRequired = it },
                placeholder = "Enter Units",
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = unitsRequired.isEmpty(),
                errorMessage = "Unit is required"
            )
            
            Spacer(Modifier.height(16.dp))
            
            // Purpose
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    Text(
                        "Purpose",
                        fontWeight = FontWeight.Medium,
                        fontSize = 16.sp,
                        color = Color.Black
                    )
                    Spacer(Modifier.width(4.dp))
                    Icon(
                        Icons.Default.Info,
                        contentDescription = "Info",
                        tint = Color.Gray,
                        modifier = Modifier.size(16.dp)
                    )
                }
                OutlinedTextField(
                    value = purpose,
                    onValueChange = { purpose = it },
                    placeholder = { Text("Enter Purpose") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = if (purpose.isEmpty()) Color.Red else Color(0xFFD32F2F),
                        unfocusedBorderColor = if (purpose.isEmpty()) Color.Red else Color.Gray
                    )
                )
                if (purpose.isEmpty()) {
                    Text(
                        "Purpose is required",
                        color = Color.Red,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
            
            Spacer(Modifier.height(16.dp))
            
            // Need Blood By
            Column {
                Text(
                    "Need Blood By",
                    fontWeight = FontWeight.Medium,
                    fontSize = 16.sp,
                    color = Color.Black
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = needBloodBy,
                    onValueChange = { needBloodBy = it },
                    placeholder = { Text("Enter Need Blood By") },
                    modifier = Modifier.fillMaxWidth(),
                    trailingIcon = {
                        IconButton(onClick = { showDatePicker = true }) {
                            Icon(Icons.Default.DateRange, contentDescription = "Select Date")
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = if (needBloodBy.isEmpty()) Color.Red else Color(0xFFD32F2F),
                        unfocusedBorderColor = if (needBloodBy.isEmpty()) Color.Red else Color.Gray
                    )
                )
                if (needBloodBy.isEmpty()) {
                    Text(
                        "DateTime is required",
                        color = Color.Red,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
            
            // Date Picker Dialog
            if (showDatePicker) {
                val datePickerState = rememberDatePickerState()
                DatePickerDialog(
                    onDismissRequest = { showDatePicker = false },
                    confirmButton = {
                        TextButton(onClick = {
                            datePickerState.selectedDateMillis?.let { millis ->
                                val date = Date(millis)
                                val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                                needBloodBy = formatter.format(date)
                            }
                            showDatePicker = false
                        }) {
                            Text("OK")
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { showDatePicker = false }) {
                            Text("Cancel")
                        }
                    }
                ) {
                    DatePicker(state = datePickerState)
                }
            }
            
            Spacer(Modifier.height(16.dp))
            
            // Patient Phone Number
            PhoneNumberField(
                label = "Patient PhoneNumber",
                value = patientPhoneNumber,
                onValueChange = { patientPhoneNumber = it },
                placeholder = "Enter Patient PhoneNumber"
            )
            
            Spacer(Modifier.height(16.dp))
            
            // Attendee Name
            FormField(
                label = "Patient Attendee Name",
                value = attendeeName,
                onValueChange = { attendeeName = it },
                placeholder = "Enter Patient Attendee Name",
                isError = attendeeName.isEmpty(),
                errorMessage = "Patient Attendee Name is required"
            )
            
            Spacer(Modifier.height(16.dp))
            
            // Attendee Phone Number
            PhoneNumberField(
                label = "Patient Attendee PhoneNumber",
                value = attendeePhoneNumber,
                onValueChange = { attendeePhoneNumber = it },
                placeholder = "Enter Patient Attendee PhoneNumber"
            )
            
            Spacer(Modifier.height(16.dp))
            
            // Add search bar above hospital list
            val shouldShowList = showHospitalList || searchQuery.isNotBlank()

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showHospitalList = !showHospitalList }
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = {
                        searchQuery = it
                        if (it.isNotBlank()) showHospitalList = true
                        if (it.isBlank()) showHospitalList = false
                    },
                    label = { Text("Search Hospital") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = {
                        IconButton(onClick = { showHospitalList = !showHospitalList }) {
                            Icon(Icons.Default.Menu, contentDescription = "Show Hospital List")
                        }
                    },
                    modifier = Modifier.fillMaxWidth().background(Color.Transparent)
                )
            }
            if (shouldShowList) {
                val filteredHospitals = hospitalList.filter {
                    it.name.contains(searchQuery, ignoreCase = true)
                }
                filteredHospitals.forEach { hospital ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable {
                                selectedHospital = hospital
                                coroutineScope.launch {
                                    val loc = getLastKnownOrFreshLocation(context)
                                    userLocation = loc
                                    if (loc != null) {
                                        val results = FloatArray(1)
                                        Location.distanceBetween(
                                            loc.latitude, loc.longitude,
                                            hospital.latLng.latitude, hospital.latLng.longitude,
                                            results
                                        )
                                        distanceToHospital = results[0] / 1000.0 // in km
                                    } else {
                                        distanceToHospital = null
                                    }
                                }
                            },
                        border = BorderStroke(1.dp, if (selectedHospital == hospital) Color(0xFFD32F2F) else Color.Gray),
                        colors = CardDefaults.cardColors(
                            containerColor = if (selectedHospital == hospital) Color(0xFFFFEBEE) else Color.White
                        )
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(hospital.name, fontWeight = FontWeight.Bold)
                            Text(hospital.address, color = Color.Gray, fontSize = 13.sp)
                            Text("Lat: ${hospital.latLng.latitude}, Lng: ${hospital.latLng.longitude}", color = Color.Gray, fontSize = 12.sp)
                        }
                    }
                }
            }
            if (selectedHospital != null && userLocation != null) {
                Spacer(Modifier.height(8.dp))
                HospitalLocationMap(
                    userLocation = userLocation!!,
                    hospitalLocation = selectedHospital!!.latLng
                )
                Spacer(Modifier.height(8.dp))
                if (distanceToHospital != null) {
                    Text("Distance to Hospital: %.2f km".format(distanceToHospital), fontWeight = FontWeight.Bold, color = Color(0xFFD32F2F))
                }
            }
            
            Spacer(Modifier.height(32.dp))
            
            // Submit Button
            Button(
                onClick = {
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
                        hospitalName = selectedHospital?.name ?: "",
                        hospitalAddress = selectedHospital?.address ?: "",
                        hospitalLat = selectedHospital?.latLng?.latitude,
                        hospitalLng = selectedHospital?.latLng?.longitude,
                        userLat = userLocation?.latitude,
                        userLng = userLocation?.longitude,
                        distanceToHospital = distanceToHospital
                    )
                    RequestHistory.requests.add(request)
                    Toast.makeText(context, "Request added to history!", Toast.LENGTH_SHORT).show()
                    onSubmitRequest(request)
                    // Go back to the previous screen (e.g., Request List) after submit
                    navController.popBackStack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
                enabled = patientName.isNotEmpty() && age.isNotEmpty() && bloodGroup.isNotEmpty() && 
                         unitsRequired.isNotEmpty() && purpose.isNotEmpty() && needBloodBy.isNotEmpty() &&
                         attendeeName.isNotEmpty() && selectedHospital != null && userLocation != null && distanceToHospital != null
            ) {
                Text(
                    "Submit Request",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
            
            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
fun FormField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    isError: Boolean = false,
    errorMessage: String = "",
    trailingIcon: @Composable (() -> Unit)? = null
) {
    Column {
        Text(
            label,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            color = Color.Black
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder) },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = keyboardOptions,
            trailingIcon = trailingIcon,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = if (isError) Color.Red else Color(0xFFD32F2F),
                unfocusedBorderColor = if (isError) Color.Red else Color.Gray
            )
        )
        if (isError) {
            Text(
                errorMessage,
                color = Color.Red,
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun PhoneNumberField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    Column {
        Text(
            label,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            color = Color.Black
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = value,
            onValueChange = { 
                if (it.length <= 10) onValueChange(it)
            },
            placeholder = { Text(placeholder) },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            leadingIcon = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(start = 8.dp)
                ) {
                    Text("🇮🇳", fontSize = 16.sp)
                    Spacer(Modifier.width(4.dp))
                    Text("+91", color = Color.Gray, fontSize = 14.sp)
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFD32F2F),
                unfocusedBorderColor = Color.Gray
            )
        )
        Text(
            "${value.length}/10",
            color = Color.Gray,
            fontSize = 12.sp,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
} 

@Composable
fun HospitalLocationMap(
    userLocation: LatLng,
    hospitalLocation: LatLng
) {
    val cameraPositionState = rememberCameraPositionState {
        position = com.google.android.gms.maps.model.CameraPosition.fromLatLngZoom(
            hospitalLocation, 13f
        )
    }
    GoogleMap(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp),
        cameraPositionState = cameraPositionState,
        properties = MapProperties(isMyLocationEnabled = true)
    ) {
        // User marker
        Marker(
            state = MarkerState(position = userLocation),
            title = "Your Location"
        )
        // Hospital marker
        Marker(
            state = MarkerState(position = hospitalLocation),
            title = "Hospital"
        )
    }
} 
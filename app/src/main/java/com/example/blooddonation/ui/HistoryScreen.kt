@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.blooddonation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.blooddonation.models.Request
import com.example.blooddonation.ui.DonationHistory
import com.example.blooddonation.ui.Donation

object RequestHistory {
    val requests = mutableStateListOf<Request>()
}

@Composable
fun HistoryScreen(userName: String) {
    var selectedTab by remember { mutableStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }
    val tabs = listOf("Blood Donation", "Blood Request")
    val donations = DonationHistory.donations
    val requests = RequestHistory.requests
    val filteredDonations = donations.filter {
        it.donorName.contains(searchQuery, ignoreCase = true) ||
        it.hospitalName.contains(searchQuery, ignoreCase = true) ||
        it.date.contains(searchQuery, ignoreCase = true)
    }
    val filteredRequests = requests.filter {
        it.patientName.contains(searchQuery, ignoreCase = true) ||
        it.dateTime.contains(searchQuery, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = userName,
                        color = Color.White)
                        },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFD32F2F)),
                actions = {
                    IconButton(onClick = { /* Settings */ }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Color.White)
                    }
                    IconButton(onClick = { /* Notifications */ }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = Color.White)
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(16.dp))
            Text("Your History", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(Modifier.height(8.dp))
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                label = { Text("Search by Name / Date") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(16.dp))
            if (selectedTab == 0) {
                // Blood Donation tab
                if (filteredDonations.isEmpty()) {
                    Text("No donations found.", color = Color.Gray, modifier = Modifier.padding(16.dp))
                } else {
                    filteredDonations.forEach { donation ->
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            Column(Modifier.padding(16.dp)) {
                                Text("Donor: ${donation.donorName}", fontWeight = FontWeight.Bold)
                                Text("Blood Group: ${donation.bloodGroup}", fontSize = 14.sp)
                                Text("Units: ${donation.units}", fontSize = 14.sp)
                                Text("Date: ${donation.date}", fontSize = 14.sp)
                                Text("Hospital: ${donation.hospitalName}", fontSize = 14.sp)
                                Text("Location: %.4f, %.4f".format(donation.hospitalLat, donation.hospitalLng), fontSize = 12.sp, color = Color.Gray)
                            }
                        }
                    }
                }
            } else {
                // Blood Request tab
                if (filteredRequests.isEmpty()) {
                    Text("No requests found.", color = Color.Gray, modifier = Modifier.padding(16.dp))
                } else {
                    filteredRequests.forEach { request ->
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            Column(Modifier.padding(16.dp)) {
                                Text(request.hospitalName, fontWeight = FontWeight.Bold)
                                Text(request.dateTime, color = Color.Gray, fontSize = 14.sp)
                                Text("Patient: ${request.patientName}", fontSize = 14.sp)
                                Text("Distance: ${request.distanceToHospital?.let { "%.2f km".format(it) } ?: "-"}", fontSize = 14.sp)
                            }
                        }
                    }
                }
            }
        }
    }
} 
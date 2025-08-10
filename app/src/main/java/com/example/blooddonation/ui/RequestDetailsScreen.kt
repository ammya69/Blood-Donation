@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.blooddonation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.blooddonation.models.Request

@Composable
fun RequestDetailsScreen(request: Request) {
    Scaffold(
        containerColor = Color.White,
        // No bottom bar needed
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(16.dp))
            Text("Request Details", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFFD32F2F))
            Spacer(Modifier.height(8.dp))
            Card(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("${request.unitsRequired} Units Required", color = Color(0xFFD32F2F), fontWeight = FontWeight.Bold)
                    Text("Patient Name: ${request.patientName}", fontWeight = FontWeight.Bold)
                    Text("Patient Age: ${request.patientAge}")
                    Text("Blood Type: ${request.bloodGroup}")
                    Text("Purpose: ${request.purpose}")
                    Text("Date and Time: ${request.dateTime}")
                    Text("Patient PhoneNumber: ${request.patientPhoneNumber}", color = Color(0xFFD32F2F))
                    Text("Patient Attendee Name: ${request.attendeeName}")
                    Text("Patient Attendee PhoneNumber: ${request.attendeePhoneNumber}", color = Color(0xFFD32F2F))
                    Text("Hospital Name: ${request.hospitalName}")
                    Text("Hospital Address: ${request.hospitalAddress}")
                    if (request.distanceToHospital != null) {
                        Text("Distance to Hospital: %.2f km".format(request.distanceToHospital), color = Color.Gray, fontSize = 14.sp)
                    }
                }
            }
        }
    }
} 
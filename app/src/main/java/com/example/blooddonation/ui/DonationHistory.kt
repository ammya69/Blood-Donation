package com.example.blooddonation.ui

import androidx.compose.runtime.mutableStateListOf

// Data class for a blood donation record
data class Donation(
    val donorName: String,
    val bloodGroup: String,
    val units: Int,
    val date: String,
    val hospitalName: String,
    val hospitalLat: Double,
    val hospitalLng: Double,
    val userLat: Double,
    val userLng: Double
    // Add more fields as needed
)

object DonationHistory {
    val donations = mutableStateListOf<Donation>()
} 
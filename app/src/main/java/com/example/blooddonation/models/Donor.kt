package com.example.blooddonation.models

/**
 * Data class representing a blood donor
 * 
 * @param uid Unique identifier from Firebase Authentication
 * @param name Full name of the donor
 * @param email Email address for authentication
 * @param bloodGroup Blood group (A+, A-, B+, B-, AB+, AB-, O+, O-)
 * @param address Physical address of the donor
 * @param mobileNumber Contact phone number
 * @param dateOfBirth Date of birth in string format
 * @param lastDonateDate Last blood donation date
 * @param weight Weight of the donor (used for eligibility)
 * @param latitude GPS latitude coordinate
 * @param longitude GPS longitude coordinate
 */
data class Donor(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val bloodGroup: String = "",
    val address: String = "",
    val mobileNumber: String = "",
    val dateOfBirth: String = "",
    val lastDonateDate: String = "",
    val weight: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val isAvailable: Boolean = true,
    val profileImageUrl: String = "",
    val emergencyContact: String = "",
    val medicalHistory: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

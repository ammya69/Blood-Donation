package com.example.blooddonation.models

import androidx.compose.runtime.mutableStateListOf

/**
 * Data class representing a blood donation record
 * 
 * @param id Unique identifier for the donation
 * @param donorId ID of the donor who made the donation
 * @param donorName Name of the donor
 * @param recipientId ID of the recipient (if known)
 * @param recipientName Name of the recipient
 * @param bloodGroup Blood group donated
 * @param units Number of units donated
 * @param date Date of donation
 * @param hospitalId ID of the hospital where donation was made
 * @param hospitalName Name of the hospital
 * @param hospitalLat Hospital's latitude coordinate
 * @param hospitalLng Hospital's longitude coordinate
 * @param userLat Donor's latitude coordinate
 * @param userLng Donor's longitude coordinate
 * @param requestId Associated request ID (if applicable)
 * @param status Status of the donation
 * @param notes Additional notes about the donation
 * @param verificationStatus Whether the donation is verified
 */
data class Donation(
    val id: String = "",
    val donorId: String = "",
    val donorName: String = "",
    val recipientId: String = "",
    val recipientName: String = "",
    val bloodGroup: String = "",
    val units: Int = 0,
    val date: String = "",
    val hospitalId: String = "",
    val hospitalName: String = "",
    val hospitalLat: Double = 0.0,
    val hospitalLng: Double = 0.0,
    val userLat: Double = 0.0,
    val userLng: Double = 0.0,
    val requestId: String = "",
    val status: DonationStatus = DonationStatus.PENDING,
    val notes: String = "",
    val verificationStatus: VerificationStatus = VerificationStatus.PENDING,
    val donationTime: String = "",
    val medicalOfficer: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

/**
 * Enum representing the status of a donation
 */
enum class DonationStatus {
    PENDING,      // Donation scheduled but not completed
    COMPLETED,    // Donation successfully completed
    CANCELLED,    // Donation was cancelled
    REJECTED,     // Donation was rejected (medical reasons)
    IN_PROGRESS   // Donation is currently in progress
}

/**
 * Enum representing the verification status of a donation
 */
enum class VerificationStatus {
    PENDING,      // Verification pending
    VERIFIED,     // Donation verified by medical staff
    REJECTED,     // Verification rejected
    EXPIRED       // Verification expired
}

/**
 * Object to manage donation history
 * This acts as a temporary data store for the application
 */
object DonationHistory {
    val donations = mutableStateListOf<Donation>()
    
    /**
     * Add a new donation to history
     */
    fun addDonation(donation: Donation) {
        donations.add(donation)
    }
    
    /**
     * Get donations by donor ID
     */
    fun getDonationsByDonor(donorId: String): List<Donation> {
        return donations.filter { it.donorId == donorId }
    }
    
    /**
     * Get donations by blood group
     */
    fun getDonationsByBloodGroup(bloodGroup: String): List<Donation> {
        return donations.filter { it.bloodGroup == bloodGroup }
    }
    
    /**
     * Get donations by hospital
     */
    fun getDonationsByHospital(hospitalId: String): List<Donation> {
        return donations.filter { it.hospitalId == hospitalId }
    }
    
    /**
     * Get donations within date range
     */
    fun getDonationsByDateRange(startDate: String, endDate: String): List<Donation> {
        return donations.filter { donation ->
            donation.date >= startDate && donation.date <= endDate
        }
    }
    
    /**
     * Get total units donated by a donor
     */
    fun getTotalUnitsByDonor(donorId: String): Int {
        return donations.filter { it.donorId == donorId && it.status == DonationStatus.COMPLETED }
            .sumOf { it.units }
    }
    
    /**
     * Get verified donations only
     */
    fun getVerifiedDonations(): List<Donation> {
        return donations.filter { it.verificationStatus == VerificationStatus.VERIFIED }
    }
}

package com.example.blooddonation.models

/**
 * Data class representing a blood request
 * 
 * @param id Unique identifier for the request
 * @param userId ID of the user who created the request
 * @param patientName Name of the patient needing blood
 * @param patientAge Age of the patient
 * @param bloodGroup Required blood group
 * @param unitsRequired Total units of blood needed
 * @param unitsDonatedByFamily Units already donated by family members
 * @param purpose Medical purpose/reason for blood requirement
 * @param dateTime When blood is needed by
 * @param patientPhoneNumber Patient's contact number
 * @param attendeeName Name of patient's attendee/caregiver
 * @param attendeePhoneNumber Attendee's contact number
 * @param hospitalName Name of the hospital
 * @param hospitalAddress Full address of the hospital
 * @param hospitalLat Hospital's latitude coordinate
 * @param hospitalLng Hospital's longitude coordinate
 * @param userLat Requester's latitude coordinate
 * @param userLng Requester's longitude coordinate
 * @param distanceToHospital Distance from requester to hospital in km
 * @param percentCollected Percentage of required blood collected
 * @param timeLeft Time remaining until blood is needed
 */
data class Request(
    val id: String = "",
    val userId: String = "",
    val patientName: String = "",
    val patientAge: String = "",
    val bloodGroup: String = "",
    val unitsRequired: Int = 0,
    val unitsDonatedByFamily: Int = 0,
    val purpose: String = "",
    val dateTime: String = "",
    val patientPhoneNumber: String = "",
    val attendeeName: String = "",
    val attendeePhoneNumber: String = "",
    val hospitalName: String = "",
    val hospitalAddress: String = "",
    val hospitalLat: Double? = null,
    val hospitalLng: Double? = null,
    val userLat: Double? = null,
    val userLng: Double? = null,
    val distanceToHospital: Double? = null,
    val percentCollected: Int = 0,
    val timeLeft: String = "",
    val status: RequestStatus = RequestStatus.ACTIVE,
    val priority: Priority = Priority.NORMAL,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val matchedDonors: List<String> = emptyList(),
    val notes: String = ""
)

/**
 * Enum representing the status of a blood request
 */
enum class RequestStatus {
    ACTIVE,       // Request is active and looking for donors
    FULFILLED,    // Request has been fulfilled
    CANCELLED,    // Request has been cancelled
    EXPIRED,      // Request has expired
    PARTIAL       // Request is partially fulfilled
}

/**
 * Enum representing the priority level of a blood request
 */
enum class Priority {
    LOW,          // Non-urgent request
    NORMAL,       // Normal priority
    HIGH,         // High priority
    EMERGENCY     // Emergency/critical request
}

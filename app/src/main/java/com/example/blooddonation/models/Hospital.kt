package com.example.blooddonation.models

import com.google.android.gms.maps.model.LatLng

/**
 * Data class representing a hospital
 * 
 * @param id Unique identifier for the hospital
 * @param name Name of the hospital
 * @param address Complete address of the hospital
 * @param latLng Geographic coordinates of the hospital
 * @param phoneNumber Contact phone number
 * @param email Email address for contact
 * @param type Type of hospital (Government, Private, etc.)
 * @param hasBloodBank Whether the hospital has a blood bank
 * @param emergencyContact Emergency contact number
 * @param website Hospital website URL
 * @param rating Average rating of the hospital
 * @param totalRatings Total number of ratings
 */
data class Hospital(
    val id: String = "",
    val name: String = "",
    val address: String = "",
    val latLng: LatLng = LatLng(0.0, 0.0),
    val phoneNumber: String = "",
    val email: String = "",
    val type: HospitalType = HospitalType.GOVERNMENT,
    val hasBloodBank: Boolean = true,
    val emergencyContact: String = "",
    val website: String = "",
    val rating: Float = 0.0f,
    val totalRatings: Int = 0,
    val services: List<String> = emptyList(),
    val workingHours: String = "24/7",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

/**
 * Enum representing different types of hospitals
 */
enum class HospitalType {
    GOVERNMENT,
    PRIVATE,
    CHARITY,
    SPECIALTY
}

/**
 * Object containing predefined hospitals in the Sangli-Miraj area
 */
object Hospitals {
    val all = listOf(
        Hospital(
            id = "1",
            name = "District Civil Hospital, Sangli",
            address = "Civil Hospital Road, Sangli, Maharashtra 416416",
            latLng = LatLng(16.852548, 74.574758),
            phoneNumber = "+91-233-2323456",
            type = HospitalType.GOVERNMENT,
            hasBloodBank = true
        ),
        Hospital(
            id = "2",
            name = "Miraj Government Medical College & Hospital (MGMC&H)",
            address = "MGMCH Road, Miraj, Maharashtra 416410",
            latLng = LatLng(16.837016, 74.647408),
            phoneNumber = "+91-233-2212345",
            type = HospitalType.GOVERNMENT,
            hasBloodBank = true
        ),
        Hospital(
            id = "3",
            name = "Primary Health Centre (PHC), Sangli",
            address = "PHC Road, Sangli, Maharashtra 416416",
            latLng = LatLng(16.8631, 74.5762),
            phoneNumber = "+91-233-2334567",
            type = HospitalType.GOVERNMENT
        ),
        Hospital(
            id = "4",
            name = "Rural Hospital, Tasgaon",
            address = "Tasgaon, Maharashtra 416312",
            latLng = LatLng(17.0300, 74.6000),
            phoneNumber = "+91-233-2445678",
            type = HospitalType.GOVERNMENT
        ),
        Hospital(
            id = "5",
            name = "Sanjeevan Hospital, Sangli",
            address = "Market Yard Road, Sangli, Maharashtra 416416",
            latLng = LatLng(16.8542, 74.5658),
            phoneNumber = "+91-233-2556789",
            type = HospitalType.PRIVATE,
            hasBloodBank = true
        ),
        Hospital(
            id = "6",
            name = "Chougule Hospital, Miraj",
            address = "Station Road, Miraj, Maharashtra 416410",
            latLng = LatLng(16.8302, 74.6365),
            phoneNumber = "+91-233-2667890",
            type = HospitalType.PRIVATE
        ),
        Hospital(
            id = "7",
            name = "Lokmanya Hospital, Sangli",
            address = "Lokmanya Colony, Sangli, Maharashtra 416416",
            latLng = LatLng(16.8600, 74.5800),
            phoneNumber = "+91-233-2778901",
            type = HospitalType.PRIVATE
        ),
        Hospital(
            id = "8",
            name = "Pandit Hospital, Sangli",
            address = "Pandit Colony, Sangli, Maharashtra 416416",
            latLng = LatLng(16.8605, 74.5750),
            phoneNumber = "+91-233-2889012",
            type = HospitalType.PRIVATE
        ),
        Hospital(
            id = "9",
            name = "Sahyadri Super Speciality Hospital, Sangli",
            address = "Sahyadri Complex, Sangli, Maharashtra 416416",
            latLng = LatLng(16.8540, 74.5660),
            phoneNumber = "+91-233-2990123",
            type = HospitalType.PRIVATE,
            hasBloodBank = true
        ),
        Hospital(
            id = "10",
            name = "Ashwini Hospital, Miraj",
            address = "Ashwini Road, Miraj, Maharashtra 416410",
            latLng = LatLng(16.8300, 74.6400),
            phoneNumber = "+91-233-3001234",
            type = HospitalType.PRIVATE
        ),
        Hospital(
            id = "11",
            name = "Kiran Hospital, Sangli",
            address = "Kiran Complex, Sangli, Maharashtra 416416",
            latLng = LatLng(16.8700, 74.5700),
            phoneNumber = "+91-233-3112345",
            type = HospitalType.PRIVATE
        ),
        Hospital(
            id = "12",
            name = "Sai Hospital, Sangli",
            address = "Sai Nagar, Sangli, Maharashtra 416416",
            latLng = LatLng(16.8500, 74.5800),
            phoneNumber = "+91-233-3223456",
            type = HospitalType.PRIVATE
        ),
        Hospital(
            id = "13",
            name = "Shree Hospital, Sangli",
            address = "Shree Complex, Sangli, Maharashtra 416416",
            latLng = LatLng(16.8550, 74.5750),
            phoneNumber = "+91-233-3334567",
            type = HospitalType.PRIVATE
        ),
        Hospital(
            id = "14",
            name = "Sushrut Hospital, Sangli",
            address = "Sushrut Road, Sangli, Maharashtra 416416",
            latLng = LatLng(16.8650, 74.5850),
            phoneNumber = "+91-233-3445678",
            type = HospitalType.PRIVATE
        ),
        Hospital(
            id = "15",
            name = "Vedant Hospital, Miraj",
            address = "Station Road, Miraj, Maharashtra 416410",
            latLng = LatLng(16.8320, 74.6350),
            phoneNumber = "+91-233-3556789",
            type = HospitalType.PRIVATE
        ),
        Hospital(
            id = "16",
            name = "Kamalnayan Bajaj Hospital, Vita",
            address = "Vita, Maharashtra 415311",
            latLng = LatLng(17.2710, 74.5370),
            phoneNumber = "+91-233-3667890",
            type = HospitalType.CHARITY,
            hasBloodBank = true
        ),
        Hospital(
            id = "17",
            name = "Shri Chhatrapati Shivaji Maharaj Hospital, Kavathe-Mahankal",
            address = "Kavathe-Mahankal, Maharashtra 416405",
            latLng = LatLng(16.9500, 74.7000),
            phoneNumber = "+91-233-3778901",
            type = HospitalType.GOVERNMENT
        )
    )
    
    /**
     * Get hospitals with blood banks only
     */
    fun getHospitalsWithBloodBank(): List<Hospital> {
        return all.filter { it.hasBloodBank }
    }
    
    /**
     * Get hospitals by type
     */
    fun getHospitalsByType(type: HospitalType): List<Hospital> {
        return all.filter { it.type == type }
    }
    
    /**
     * Find hospital by ID
     */
    fun findById(id: String): Hospital? {
        return all.find { it.id == id }
    }
    
    /**
     * Search hospitals by name
     */
    fun searchByName(query: String): List<Hospital> {
        return all.filter { it.name.contains(query, ignoreCase = true) }
    }
}

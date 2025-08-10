package com.example.blooddonation.utils

import com.example.blooddonation.models.BloodGroupCompatibility

/**
 * Utility class for blood group validation and operations
 */
object BloodGroupValidator {
    
    /**
     * Validate if a blood group string is valid
     */
    fun isValidBloodGroup(bloodGroup: String): Boolean {
        return BloodGroupCompatibility.isValidBloodGroup(bloodGroup)
    }
    
    /**
     * Get standardized blood group format
     */
    fun getStandardFormat(bloodGroup: String): String? {
        val cleanedGroup = bloodGroup.uppercase().replace("VE", "")
        return if (BloodGroupCompatibility.getAllBloodGroups().contains(cleanedGroup)) {
            cleanedGroup
        } else null
    }
    
    /**
     * Check if two blood groups are compatible for donation
     */
    fun canDonateBlood(donorBloodGroup: String, recipientBloodGroup: String): Boolean {
        return BloodGroupCompatibility.canDonate(donorBloodGroup, recipientBloodGroup)
    }
    
    /**
     * Get all valid blood group options for UI dropdowns
     */
    fun getAllBloodGroups(): List<String> {
        return BloodGroupCompatibility.getAllBloodGroups().sorted()
    }
}

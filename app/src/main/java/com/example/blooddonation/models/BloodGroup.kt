package com.example.blooddonation.models

/**
 * Data class representing blood group information and compatibility
 */
data class BloodGroup(
    val type: String = "",
    val canDonateTo: List<String> = emptyList(),
    val canReceiveFrom: List<String> = emptyList(),
    val isUniversalDonor: Boolean = false,
    val isUniversalReceiver: Boolean = false,
    val description: String = ""
)

/**
 * Object containing blood group compatibility information
 */
object BloodGroupCompatibility {
    
    val bloodGroups = mapOf(
        "O-" to BloodGroup(
            type = "O-",
            canDonateTo = listOf("O-", "O+", "A-", "A+", "B-", "B+", "AB-", "AB+"),
            canReceiveFrom = listOf("O-"),
            isUniversalDonor = true,
            description = "Universal donor - can donate to all blood groups"
        ),
        "O+" to BloodGroup(
            type = "O+",
            canDonateTo = listOf("O+", "A+", "B+", "AB+"),
            canReceiveFrom = listOf("O-", "O+"),
            description = "Can donate to positive blood groups"
        ),
        "A-" to BloodGroup(
            type = "A-",
            canDonateTo = listOf("A-", "A+", "AB-", "AB+"),
            canReceiveFrom = listOf("O-", "A-"),
            description = "Can donate to A and AB blood groups"
        ),
        "A+" to BloodGroup(
            type = "A+",
            canDonateTo = listOf("A+", "AB+"),
            canReceiveFrom = listOf("O-", "O+", "A-", "A+"),
            description = "Can donate to A+ and AB+"
        ),
        "B-" to BloodGroup(
            type = "B-",
            canDonateTo = listOf("B-", "B+", "AB-", "AB+"),
            canReceiveFrom = listOf("O-", "B-"),
            description = "Can donate to B and AB blood groups"
        ),
        "B+" to BloodGroup(
            type = "B+",
            canDonateTo = listOf("B+", "AB+"),
            canReceiveFrom = listOf("O-", "O+", "B-", "B+"),
            description = "Can donate to B+ and AB+"
        ),
        "AB-" to BloodGroup(
            type = "AB-",
            canDonateTo = listOf("AB-", "AB+"),
            canReceiveFrom = listOf("O-", "A-", "B-", "AB-"),
            description = "Can donate to AB blood groups"
        ),
        "AB+" to BloodGroup(
            type = "AB+",
            canDonateTo = listOf("AB+"),
            canReceiveFrom = listOf("O-", "O+", "A-", "A+", "B-", "B+", "AB-", "AB+"),
            isUniversalReceiver = true,
            description = "Universal receiver - can receive from all blood groups"
        )
    )
    
    /**
     * Check if donor can donate to recipient
     */
    fun canDonate(donorBloodGroup: String, recipientBloodGroup: String): Boolean {
        val donor = bloodGroups[donorBloodGroup]
        return donor?.canDonateTo?.contains(recipientBloodGroup) ?: false
    }
    
    /**
     * Get compatible donors for a blood group
     */
    fun getCompatibleDonors(recipientBloodGroup: String): List<String> {
        val recipient = bloodGroups[recipientBloodGroup]
        return recipient?.canReceiveFrom ?: emptyList()
    }
    
    /**
     * Get compatible recipients for a donor
     */
    fun getCompatibleRecipients(donorBloodGroup: String): List<String> {
        val donor = bloodGroups[donorBloodGroup]
        return donor?.canDonateTo ?: emptyList()
    }
    
    /**
     * Get all blood group types
     */
    fun getAllBloodGroups(): List<String> {
        return bloodGroups.keys.toList()
    }
    
    /**
     * Check if blood group is valid
     */
    fun isValidBloodGroup(bloodGroup: String): Boolean {
        return bloodGroups.containsKey(bloodGroup)
    }
}

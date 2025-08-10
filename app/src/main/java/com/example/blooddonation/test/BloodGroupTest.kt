package com.example.blooddonation.test

import com.example.blooddonation.models.BloodGroup
import com.example.blooddonation.models.BloodGroupCompatibility

/**
 * Test class to verify BloodGroup functionality
 */
object BloodGroupTest {
    
    fun testBloodGroupFunctions() {
        // Test 1: Check if blood group is valid
        val isValid = BloodGroupCompatibility.isValidBloodGroup("A+")
        println("A+ is valid: $isValid")
        
        // Test 2: Check donation compatibility
        val canDonate = BloodGroupCompatibility.canDonate("O-", "A+")
        println("O- can donate to A+: $canDonate")
        
        // Test 3: Get compatible donors
        val compatibleDonors = BloodGroupCompatibility.getCompatibleDonors("AB+")
        println("Compatible donors for AB+: $compatibleDonors")
        
        // Test 4: Get all blood groups
        val allGroups = BloodGroupCompatibility.getAllBloodGroups()
        println("All blood groups: $allGroups")
        
        // Test 5: Create blood group object
        val bloodGroupData = BloodGroupCompatibility.bloodGroups["O-"]
        println("O- details: ${bloodGroupData?.description}")
    }
}

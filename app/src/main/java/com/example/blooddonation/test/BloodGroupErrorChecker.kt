package com.example.blooddonation.test

import com.example.blooddonation.models.BloodGroup
import com.example.blooddonation.models.BloodGroupCompatibility

/**
 * Comprehensive test to validate BloodGroup model functionality
 */
object BloodGroupErrorChecker {
    
    fun checkForErrors(): List<String> {
        val errors = mutableListOf<String>()
        
        // Test 1: Check if all blood groups are valid
        val expectedBloodGroups = setOf("O-", "O+", "A-", "A+", "B-", "B+", "AB-", "AB+")
        val actualBloodGroups = BloodGroupCompatibility.getAllBloodGroups().toSet()
        
        if (actualBloodGroups != expectedBloodGroups) {
            errors.add("ERROR: Missing blood groups. Expected: $expectedBloodGroups, Got: $actualBloodGroups")
        }
        
        // Test 2: Validate universal donor (O-)
        val universalDonor = BloodGroupCompatibility.bloodGroups["O-"]
        if (universalDonor?.isUniversalDonor != true) {
            errors.add("ERROR: O- should be marked as universal donor")
        }
        
        if (universalDonor?.canDonateTo?.size != 8) {
            errors.add("ERROR: O- should be able to donate to all 8 blood groups, got: ${universalDonor?.canDonateTo?.size}")
        }
        
        // Test 3: Validate universal receiver (AB+)
        val universalReceiver = BloodGroupCompatibility.bloodGroups["AB+"]
        if (universalReceiver?.isUniversalReceiver != true) {
            errors.add("ERROR: AB+ should be marked as universal receiver")
        }
        
        if (universalReceiver?.canReceiveFrom?.size != 8) {
            errors.add("ERROR: AB+ should be able to receive from all 8 blood groups, got: ${universalReceiver?.canReceiveFrom?.size}")
        }
        
        // Test 4: Check donation compatibility logic
        if (!BloodGroupCompatibility.canDonate("O-", "A+")) {
            errors.add("ERROR: O- should be able to donate to A+")
        }
        
        if (BloodGroupCompatibility.canDonate("A+", "B-")) {
            errors.add("ERROR: A+ should NOT be able to donate to B-")
        }
        
        // Test 5: Check if AB+ can only donate to itself
        val abPositive = BloodGroupCompatibility.bloodGroups["AB+"]
        if (abPositive?.canDonateTo != listOf("AB+")) {
            errors.add("ERROR: AB+ should only be able to donate to AB+, got: ${abPositive?.canDonateTo}")
        }
        
        // Test 6: Check if O- can only receive from itself
        val oNegative = BloodGroupCompatibility.bloodGroups["O-"]
        if (oNegative?.canReceiveFrom != listOf("O-")) {
            errors.add("ERROR: O- should only be able to receive from O-, got: ${oNegative?.canReceiveFrom}")
        }
        
        // Test 7: Validate function returns
        if (!BloodGroupCompatibility.isValidBloodGroup("A+")) {
            errors.add("ERROR: isValidBloodGroup should return true for A+")
        }
        
        if (BloodGroupCompatibility.isValidBloodGroup("X+")) {
            errors.add("ERROR: isValidBloodGroup should return false for invalid blood group X+")
        }
        
        // Test 8: Check compatible donors for AB+
        val compatibleDonors = BloodGroupCompatibility.getCompatibleDonors("AB+")
        if (compatibleDonors.size != 8) {
            errors.add("ERROR: AB+ should have 8 compatible donors, got: ${compatibleDonors.size}")
        }
        
        // Test 9: Check compatible recipients for O-
        val compatibleRecipients = BloodGroupCompatibility.getCompatibleRecipients("O-")
        if (compatibleRecipients.size != 8) {
            errors.add("ERROR: O- should have 8 compatible recipients, got: ${compatibleRecipients.size}")
        }
        
        return errors
    }
    
    fun printResults() {
        val errors = checkForErrors()
        if (errors.isEmpty()) {
            println("✅ SUCCESS: No errors found in BloodGroup model!")
            println("✅ All blood group compatibility rules are correct")
            println("✅ All functions work as expected")
        } else {
            println("❌ ERRORS FOUND:")
            errors.forEach { println("   $it") }
        }
    }
}

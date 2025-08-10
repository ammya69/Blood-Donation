package com.example.blooddonation.utils

import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit

/**
 * Utility object for date and time operations
 */
object DateTimeUtils {
    
    // Common date formats
    const val DATE_FORMAT_DISPLAY = "dd MMM yyyy"
    const val DATE_FORMAT_API = "yyyy-MM-dd"
    const val DATETIME_FORMAT_DISPLAY = "dd MMM yyyy, hh:mm a"
    const val DATETIME_FORMAT_API = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"
    const val TIME_FORMAT_DISPLAY = "hh:mm a"
    
    /**
     * Get current date in specified format
     */
    fun getCurrentDate(format: String = DATE_FORMAT_DISPLAY): String {
        val sdf = SimpleDateFormat(format, Locale.getDefault())
        return sdf.format(Date())
    }
    
    /**
     * Get current timestamp
     */
    fun getCurrentTimestamp(): Long {
        return System.currentTimeMillis()
    }
    
    /**
     * Format timestamp to readable date
     */
    fun formatTimestamp(timestamp: Long, format: String = DATE_FORMAT_DISPLAY): String {
        val sdf = SimpleDateFormat(format, Locale.getDefault())
        return sdf.format(Date(timestamp))
    }
    
    /**
     * Parse date string to timestamp
     */
    fun parseDate(dateString: String, format: String = DATE_FORMAT_API): Long? {
        return try {
            val sdf = SimpleDateFormat(format, Locale.getDefault())
            sdf.parse(dateString)?.time
        } catch (e: Exception) {
            null
        }
    }
    
    /**
     * Check if date is today
     */
    fun isToday(timestamp: Long): Boolean {
        val today = Calendar.getInstance()
        val date = Calendar.getInstance().apply { timeInMillis = timestamp }
        
        return today.get(Calendar.YEAR) == date.get(Calendar.YEAR) &&
                today.get(Calendar.DAY_OF_YEAR) == date.get(Calendar.DAY_OF_YEAR)
    }
    
    /**
     * Check if date is yesterday
     */
    fun isYesterday(timestamp: Long): Boolean {
        val yesterday = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -1) }
        val date = Calendar.getInstance().apply { timeInMillis = timestamp }
        
        return yesterday.get(Calendar.YEAR) == date.get(Calendar.YEAR) &&
                yesterday.get(Calendar.DAY_OF_YEAR) == date.get(Calendar.DAY_OF_YEAR)
    }
    
    /**
     * Get relative time string (e.g., "2 hours ago", "Yesterday", "3 days ago")
     */
    fun getRelativeTime(timestamp: Long): String {
        val now = System.currentTimeMillis()
        val diff = now - timestamp
        
        return when {
            diff < TimeUnit.MINUTES.toMillis(1) -> "Just now"
            diff < TimeUnit.HOURS.toMillis(1) -> {
                val minutes = TimeUnit.MILLISECONDS.toMinutes(diff)
                "$minutes minute${if (minutes > 1) "s" else ""} ago"
            }
            isToday(timestamp) -> {
                val hours = TimeUnit.MILLISECONDS.toHours(diff)
                "$hours hour${if (hours > 1) "s" else ""} ago"
            }
            isYesterday(timestamp) -> "Yesterday"
            diff < TimeUnit.DAYS.toMillis(7) -> {
                val days = TimeUnit.MILLISECONDS.toDays(diff)
                "$days day${if (days > 1) "s" else ""} ago"
            }
            else -> formatTimestamp(timestamp, DATE_FORMAT_DISPLAY)
        }
    }
    
    /**
     * Calculate age from date of birth
     */
    fun calculateAge(dateOfBirth: String, format: String = DATE_FORMAT_API): Int? {
        return try {
            val sdf = SimpleDateFormat(format, Locale.getDefault())
            val birthDate = sdf.parse(dateOfBirth) ?: return null
            
            val birthCalendar = Calendar.getInstance().apply { time = birthDate }
            val today = Calendar.getInstance()
            
            var age = today.get(Calendar.YEAR) - birthCalendar.get(Calendar.YEAR)
            
            if (today.get(Calendar.DAY_OF_YEAR) < birthCalendar.get(Calendar.DAY_OF_YEAR)) {
                age--
            }
            
            age
        } catch (e: Exception) {
            null
        }
    }
    
    /**
     * Check if user is eligible to donate based on last donation date
     * (Minimum 56 days gap between whole blood donations)
     */
    fun isEligibleToDonate(lastDonationDate: String?, format: String = DATE_FORMAT_API): Boolean {
        if (lastDonationDate.isNullOrEmpty()) return true
        
        val lastDonation = parseDate(lastDonationDate, format) ?: return true
        val now = System.currentTimeMillis()
        val daysSinceLastDonation = TimeUnit.MILLISECONDS.toDays(now - lastDonation)
        
        return daysSinceLastDonation >= 56 // Minimum 8 weeks gap
    }
    
    /**
     * Get next eligible donation date
     */
    fun getNextEligibleDonationDate(lastDonationDate: String?, format: String = DATE_FORMAT_API): String? {
        if (lastDonationDate.isNullOrEmpty()) return null
        
        val lastDonation = parseDate(lastDonationDate, format) ?: return null
        val nextEligibleDate = lastDonation + TimeUnit.DAYS.toMillis(56)
        
        return formatTimestamp(nextEligibleDate, format)
    }
    
    /**
     * Check if date is in the future
     */
    fun isFutureDate(timestamp: Long): Boolean {
        return timestamp > System.currentTimeMillis()
    }
    
    /**
     * Check if date is in the past
     */
    fun isPastDate(timestamp: Long): Boolean {
        return timestamp < System.currentTimeMillis()
    }
    
    /**
     * Get start of day timestamp
     */
    fun getStartOfDay(timestamp: Long): Long {
        val calendar = Calendar.getInstance().apply {
            timeInMillis = timestamp
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return calendar.timeInMillis
    }
    
    /**
     * Get end of day timestamp
     */
    fun getEndOfDay(timestamp: Long): Long {
        val calendar = Calendar.getInstance().apply {
            timeInMillis = timestamp
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 59)
            set(Calendar.SECOND, 59)
            set(Calendar.MILLISECOND, 999)
        }
        return calendar.timeInMillis
    }
}

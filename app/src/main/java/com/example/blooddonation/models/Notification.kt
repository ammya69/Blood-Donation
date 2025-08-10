package com.example.blooddonation.models

/**
 * Data class representing a notification
 * 
 * @param id Unique identifier for the notification
 * @param userId ID of the user who should receive the notification
 * @param title Title of the notification
 * @param message Body/content of the notification
 * @param type Type of notification
 * @param priority Priority level of the notification
 * @param isRead Whether the notification has been read
 * @param actionUrl URL to open when notification is clicked
 * @param imageUrl URL of image to display in notification
 * @param createdAt Timestamp when notification was created
 * @param expiresAt Timestamp when notification expires
 */
data class Notification(
    val id: String = "",
    val userId: String = "",
    val title: String = "",
    val message: String = "",
    val type: NotificationType = NotificationType.GENERAL,
    val priority: NotificationPriority = NotificationPriority.NORMAL,
    val isRead: Boolean = false,
    val actionUrl: String = "",
    val imageUrl: String = "",
    val data: Map<String, String> = emptyMap(),
    val createdAt: Long = System.currentTimeMillis(),
    val expiresAt: Long? = null
)

/**
 * Enum representing different types of notifications
 */
enum class NotificationType {
    GENERAL,           // General notifications
    BLOOD_REQUEST,     // New blood request notifications
    DONATION_REMINDER, // Reminder to donate blood
    EMERGENCY_ALERT,   // Emergency blood requirement alerts
    APPOINTMENT,       // Appointment related notifications
    STATUS_UPDATE,     // Status updates on requests/donations
    SYSTEM,            // System notifications
    PROMOTIONAL        // Promotional notifications
}

/**
 * Enum representing notification priority levels
 */
enum class NotificationPriority {
    LOW,               // Low priority notifications
    NORMAL,            // Normal priority notifications
    HIGH,              // High priority notifications
    EMERGENCY          // Emergency notifications
}

/**
 * Data class representing user preferences for notifications
 * 
 * @param userId ID of the user
 * @param enablePushNotifications Whether push notifications are enabled
 * @param enableEmailNotifications Whether email notifications are enabled
 * @param enableSMSNotifications Whether SMS notifications are enabled
 * @param bloodRequestAlerts Whether to receive blood request alerts
 * @param emergencyAlerts Whether to receive emergency alerts
 * @param donationReminders Whether to receive donation reminders
 * @param promotionalNotifications Whether to receive promotional notifications
 * @param quietHoursStart Start time for quiet hours (no notifications)
 * @param quietHoursEnd End time for quiet hours
 */
data class NotificationPreferences(
    val userId: String = "",
    val enablePushNotifications: Boolean = true,
    val enableEmailNotifications: Boolean = true,
    val enableSMSNotifications: Boolean = false,
    val bloodRequestAlerts: Boolean = true,
    val emergencyAlerts: Boolean = true,
    val donationReminders: Boolean = true,
    val promotionalNotifications: Boolean = false,
    val quietHoursStart: String = "22:00",
    val quietHoursEnd: String = "08:00",
    val updatedAt: Long = System.currentTimeMillis()
)

package com.example.blooddonation

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.multidex.MultiDex
import com.google.firebase.FirebaseApp
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.google.firebase.messaging.FirebaseMessaging

class BloodDonationApp : Application() {
    
    companion object {
        lateinit var instance: BloodDonationApp
            private set
    }
    
    override fun onCreate() {
        super.onCreate()
        instance = this
        
        // Initialize Firebase
        FirebaseApp.initializeApp(this)
        
        // Enable Crashlytics in production
        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true)
        
        // Create notification channels for Android 8.0+
        createNotificationChannels()
        
        // Subscribe to FCM topics
        subscribeToTopics()
    }
    
    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(base)
        MultiDex.install(this)
    }
    
    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val notificationManager = getSystemService(NotificationManager::class.java)
            
            // Main notification channel
            val mainChannel = NotificationChannel(
                getString(R.string.default_notification_channel_id),
                getString(R.string.default_notification_channel_name),
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = getString(R.string.default_notification_channel_description)
                enableLights(true)
                enableVibration(true)
            }
            
            // Emergency notification channel
            val emergencyChannel = NotificationChannel(
                "emergency_channel",
                "Emergency Alerts",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Urgent blood donation requests"
                enableLights(true)
                enableVibration(true)
                setShowBadge(true)
            }
            
            // General notification channel
            val generalChannel = NotificationChannel(
                "general_channel",
                "General Updates",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "General app updates and information"
                enableLights(false)
                enableVibration(false)
            }
            
            notificationManager.createNotificationChannels(
                listOf(mainChannel, emergencyChannel, generalChannel)
            )
        }
    }
    
    private fun subscribeToTopics() {
        // Subscribe to general blood donation topic
        FirebaseMessaging.getInstance().subscribeToTopic("blood_donation")
        
        // Subscribe to emergency alerts
        FirebaseMessaging.getInstance().subscribeToTopic("emergency_alerts")
        
        // Subscribe to regional updates (you can customize based on user location)
        FirebaseMessaging.getInstance().subscribeToTopic("regional_updates")
    }
} 
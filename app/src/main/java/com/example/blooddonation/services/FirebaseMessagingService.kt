package com.example.blooddonation.services

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.util.Log
import androidx.core.app.NotificationCompat
import com.example.blooddonation.MainActivity
import com.example.blooddonation.R
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class BloodDonationFirebaseMessagingService : FirebaseMessagingService() {
    
    companion object {
        private const val TAG = "BloodDonationFCM"
        private const val NOTIFICATION_ID = 1001
    }
    
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d(TAG, "New FCM token: $token")
        
        // Send token to your server
        sendRegistrationToServer(token)
    }
    
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)
        Log.d(TAG, "From: ${remoteMessage.from}")
        
        // Check if message contains a data payload
        remoteMessage.data.isNotEmpty().let {
            Log.d(TAG, "Message data payload: ${remoteMessage.data}")
        }
        
        // Check if message contains a notification payload
        remoteMessage.notification?.let {
            Log.d(TAG, "Message Notification Body: ${it.body}")
            sendNotification(it.title, it.body)
        }
    }
    
    private fun sendRegistrationToServer(token: String) {
        Log.d(TAG, "Sending FCM token to server: $token")
        
        // Get current user
        val currentUser = FirebaseAuth.getInstance().currentUser
        if (currentUser != null) {
            // Update user's FCM token in Firebase Database
            val userRef = FirebaseDatabase.getInstance().getReference("users/${currentUser.uid}")
            val updates = mapOf("fcmToken" to token)
            
            userRef.updateChildren(updates)
                .addOnSuccessListener {
                    Log.d(TAG, "FCM token updated successfully in database")
                }
                .addOnFailureListener { exception ->
                    Log.e(TAG, "Failed to update FCM token in database", exception)
                }
        } else {
            Log.w(TAG, "User not authenticated, skipping token registration")
        }
    }
    
    private fun sendNotification(title: String?, messageBody: String?) {
        val intent = Intent(this, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        }
        
        val pendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_ONE_SHOT or PendingIntent.FLAG_IMMUTABLE
        )
        
        val channelId = getString(R.string.default_notification_channel_id)
        val defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        
        val notificationBuilder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title ?: getString(R.string.app_name))
            .setContentText(messageBody)
            .setAutoCancel(true)
            .setSound(defaultSoundUri)
            .setContentIntent(pendingIntent)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
        
        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(NOTIFICATION_ID, notificationBuilder.build())
    }
} 
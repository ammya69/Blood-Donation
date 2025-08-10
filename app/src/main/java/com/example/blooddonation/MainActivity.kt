package com.example.blooddonation

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.*
import androidx.core.app.ActivityCompat
import com.example.blooddonation.ui.MainNavHost
import com.example.blooddonation.ui.AuthNavHost
import com.google.firebase.auth.FirebaseAuth
import com.google.android.gms.location.LocationServices
import android.app.Activity
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.*

import android.content.IntentSender

import android.content.Intent

class MainActivity : ComponentActivity() {
    private val REQUEST_CHECK_SETTINGS = 1001

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Request location permission if not granted
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), 0)
        } else {
            promptEnableLocation(this)
        }

        setContent {
            var isLoggedIn by remember { mutableStateOf(FirebaseAuth.getInstance().currentUser != null) }
            if (isLoggedIn) {
                MainNavHost()
            } else {
                AuthNavHost(onAuthSuccess = { isLoggedIn = true })
            }
        }
    }

    private fun promptEnableLocation(activity: Activity) {
        val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 10000)
            .setWaitForAccurateLocation(false)
            .setMinUpdateIntervalMillis(5000)
            .build()
        val builder = LocationSettingsRequest.Builder().addLocationRequest(locationRequest)
        val client: SettingsClient = LocationServices.getSettingsClient(activity)
        val task = client.checkLocationSettings(builder.build())
        task.addOnFailureListener { exception ->
            if (exception is ResolvableApiException) {
                try {
                    exception.startResolutionForResult(activity, REQUEST_CHECK_SETTINGS)
                } catch (sendEx: IntentSender.SendIntentException) {
                    // Ignore the error.
                }
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_CHECK_SETTINGS) {
            // The user was prompted to enable location
            // You can check if location is now enabled
        }
    }
}
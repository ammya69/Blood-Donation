package com.example.blooddonation.utils

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.math.*

/**
 * Utility object for location-related operations
 */
object LocationUtils {
    
    /**
     * Calculate distance between two coordinates in kilometers
     * 
     * @param lat1 Latitude of first point
     * @param lon1 Longitude of first point
     * @param lat2 Latitude of second point
     * @param lon2 Longitude of second point
     * @return Distance in kilometers
     */
    fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val results = FloatArray(1)
        Location.distanceBetween(lat1, lon1, lat2, lon2, results)
        return (results[0] / 1000.0) // Convert to kilometers
    }
    
    /**
     * Calculate distance between two LatLng points
     */
    fun calculateDistance(point1: LatLng, point2: LatLng): Double {
        return calculateDistance(point1.latitude, point1.longitude, point2.latitude, point2.longitude)
    }
    
    /**
     * Check if location is within specified radius
     * 
     * @param currentLocation Current location
     * @param targetLocation Target location
     * @param radiusKm Radius in kilometers
     * @return True if within radius, false otherwise
     */
    fun isWithinRadius(currentLocation: LatLng, targetLocation: LatLng, radiusKm: Double): Boolean {
        val distance = calculateDistance(currentLocation, targetLocation)
        return distance <= radiusKm
    }
    
    /**
     * Format distance for display
     * 
     * @param distanceKm Distance in kilometers
     * @return Formatted distance string
     */
    fun formatDistance(distanceKm: Double): String {
        return when {
            distanceKm < 1.0 -> "${(distanceKm * 1000).toInt()} m"
            distanceKm < 10.0 -> "${"%.1f".format(distanceKm)} km"
            else -> "${distanceKm.toInt()} km"
        }
    }
    
    /**
     * Get nearby locations within specified radius
     * 
     * @param currentLocation Current location
     * @param locations List of locations to search
     * @param radiusKm Search radius in kilometers
     * @return List of locations within radius, sorted by distance
     */
    fun <T> getNearbyLocations(
        currentLocation: LatLng,
        locations: List<T>,
        radiusKm: Double,
        getLocationFunction: (T) -> LatLng
    ): List<Pair<T, Double>> {
        return locations.mapNotNull { location ->
            val targetLocation = getLocationFunction(location)
            val distance = calculateDistance(currentLocation, targetLocation)
            if (distance <= radiusKm) {
                Pair(location, distance)
            } else {
                null
            }
        }.sortedBy { it.second }
    }
    
    /**
     * Check if location coordinates are valid
     */
    fun isValidLocation(latitude: Double, longitude: Double): Boolean {
        return latitude in -90.0..90.0 && longitude in -180.0..180.0
    }
    
    /**
     * Check if LatLng is valid
     */
    fun isValidLocation(latLng: LatLng): Boolean {
        return isValidLocation(latLng.latitude, latLng.longitude)
    }
    
    /**
     * Get center point of multiple locations
     */
    fun getCenterPoint(locations: List<LatLng>): LatLng? {
        if (locations.isEmpty()) return null
        
        val avgLat = locations.map { it.latitude }.average()
        val avgLng = locations.map { it.longitude }.average()
        
        return LatLng(avgLat, avgLng)
    }
    
    /**
     * Get bounds that contain all locations with padding
     */
    fun getBounds(locations: List<LatLng>, paddingKm: Double = 1.0): Pair<LatLng, LatLng>? {
        if (locations.isEmpty()) return null
        
        val minLat = locations.minOfOrNull { it.latitude } ?: return null
        val maxLat = locations.maxOfOrNull { it.latitude } ?: return null
        val minLng = locations.minOfOrNull { it.longitude } ?: return null
        val maxLng = locations.maxOfOrNull { it.longitude } ?: return null
        
        // Add padding (approximate conversion from km to degrees)
        val latPadding = paddingKm / 111.0 // 1 degree lat ≈ 111 km
        val lngPadding = paddingKm / (111.0 * cos(Math.toRadians((minLat + maxLat) / 2)))
        
        val southwest = LatLng(minLat - latPadding, minLng - lngPadding)
        val northeast = LatLng(maxLat + latPadding, maxLng + lngPadding)
        
        return Pair(southwest, northeast)
    }
}

/**
 * Get the user's last known location or request fresh location
 * 
 * @param context Application context
 * @return LatLng of user's location or null if not available
 */
suspend fun getLastKnownOrFreshLocation(context: Context): LatLng? {
    // Check if location permissions are granted
    if (ActivityCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) != PackageManager.PERMISSION_GRANTED &&
        ActivityCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) != PackageManager.PERMISSION_GRANTED
    ) {
        return null
    }

    val fusedLocationClient: FusedLocationProviderClient = 
        LocationServices.getFusedLocationProviderClient(context)

    return suspendCancellableCoroutine { continuation ->
        try {
            fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
                if (location != null) {
                    continuation.resume(LatLng(location.latitude, location.longitude))
                } else {
                    // If no last known location, try to get current location
                    fusedLocationClient.getCurrentLocation(
                        com.google.android.gms.location.Priority.PRIORITY_HIGH_ACCURACY,
                        null
                    ).addOnSuccessListener { currentLocation ->
                        if (currentLocation != null) {
                            continuation.resume(LatLng(currentLocation.latitude, currentLocation.longitude))
                        } else {
                            continuation.resume(null)
                        }
                    }.addOnFailureListener {
                        continuation.resume(null)
                    }
                }
            }.addOnFailureListener {
                continuation.resume(null)
            }
        } catch (e: Exception) {
            continuation.resume(null)
        }
    }
}

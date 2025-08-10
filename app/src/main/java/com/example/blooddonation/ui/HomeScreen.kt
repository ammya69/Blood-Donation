package com.example.blooddonation.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.google.maps.android.compose.*
import com.example.blooddonation.models.Donor
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.MapProperties
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.example.blooddonation.R

@Composable
fun HomeScreen(donors: List<Donor>, userLocation: LatLng) {
    val cameraPositionState = rememberCameraPositionState {
        position = com.google.android.gms.maps.model.CameraPosition.fromLatLngZoom(userLocation, 12f)
    }
    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState,
        properties = MapProperties(isMyLocationEnabled = true)
    ) {
        // Custom marker for user's current location
        Marker(
            state = MarkerState(position = userLocation),
            icon = BitmapDescriptorFactory.fromResource(R.drawable.pin)
        )
        donors.forEach { donor ->
            Marker(
                state = MarkerState(position = LatLng(donor.latitude, donor.longitude)),
                title = donor.name,
                snippet = donor.bloodGroup
            )
        }
    }
} 
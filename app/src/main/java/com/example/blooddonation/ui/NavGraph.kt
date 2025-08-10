package com.example.blooddonation.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.blooddonation.models.Donor
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import com.example.blooddonation.FirebaseHelper

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController(),
    onLogin: (String, String) -> Unit,
    onRegister: (
        name: String,
        email: String,
        password: String,
        bloodGroup: String,
        mobileNumber: String,
        dateOfBirth: String,
        weight: String,
        latitude: Double,
        longitude: Double
    ) -> Unit = { _, _, _, _, _, _, _, _, _ -> },
    donors: List<Donor>,
    userLocation: com.google.android.gms.maps.model.LatLng,
    currentDonor: Donor?
) {
    val context = LocalContext.current
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLoginSuccess = { navController.navigate("home") },
                onNavigateToRegister = { navController.navigate("register") }
            )
        }
        composable("register") {
            RegisterScreen(
                onRegister = { name, email, password, bloodGroup, mobileNumber, dateOfBirth, weight, lat, lng ->
                    FirebaseHelper.registerUser(email, password) { success, error ->
                        if (success) {
                            val uid = FirebaseHelper.auth.currentUser?.uid ?: ""
                            if (uid.isEmpty()) {
                                Toast.makeText(context, "UID is empty! Registration failed.", Toast.LENGTH_LONG).show()
                                return@registerUser
                            }
                            val donor = Donor(
                                uid = uid,
                                name = name,
                                email = email,
                                bloodGroup = bloodGroup,
                                mobileNumber = mobileNumber,
                                dateOfBirth = dateOfBirth,
                                weight = weight,
                                latitude = lat,
                                longitude = lng
                            )
                            FirebaseHelper.addDonor(donor) { donorSuccess, donorError ->
                                if (donorSuccess) {
                                    Toast.makeText(context, "Registration successful!", Toast.LENGTH_SHORT).show()
                                    navController.navigate("profile/${uid}") // Navigate to profile with UID
                                } else {
                                    Toast.makeText(context, "Donor save failed: $donorError", Toast.LENGTH_LONG).show()
                                }
                            }
                        } else {
                            Toast.makeText(context, "Registration failed: $error", Toast.LENGTH_LONG).show()
                        }
                    }
                },
                onNavigateToLogin = { navController.popBackStack() }
            )
        }
        composable("profile/{uid}") { backStackEntry ->
            val uid = backStackEntry.arguments?.getString("uid") ?: ""
            ProfileScreen(uid = uid)
        }
        composable("home") {
            HomeScreen(donors = donors, userLocation = userLocation)
        }
        composable("request_map") {
            RequestMapScreen()
        }
    }
}



package com.example.blooddonation.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.blooddonation.FirebaseHelper
import com.example.blooddonation.models.Donor
import android.widget.Toast

@Composable
fun AuthNavHost(onAuthSuccess: () -> Unit) {
    val navController = rememberNavController()
    val context = LocalContext.current
    NavHost(navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLoginSuccess = { onAuthSuccess() },
                onNavigateToRegister = { navController.navigate("register") }
            )
        }
        composable("register") {
            RegisterScreen(
                onRegister = { name, email, password, bloodGroup, mobileNumber, dateOfBirth, weight, latitude, longitude ->
                    FirebaseHelper.registerUser(email, password) { success, errorMsg ->
                        if (success) {
                            val uid = FirebaseHelper.auth.currentUser?.uid
                            if (uid.isNullOrEmpty()) {
                                Toast.makeText(context, "Registration failed: UID is empty!", Toast.LENGTH_LONG).show()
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
                                latitude = latitude,
                                longitude = longitude
                            )
                            FirebaseHelper.addDonor(donor) { donorSuccess, donorError ->
                                if (donorSuccess) {
                                    Toast.makeText(context, "Registration successful! Please sign in.", Toast.LENGTH_SHORT).show()
                                    navController.popBackStack("register", inclusive = true)
                                } else {
                                    Toast.makeText(context, donorError ?: "Failed to save donor data", Toast.LENGTH_SHORT).show()
                                }
                            }
                        } else {
                            Toast.makeText(context, errorMsg ?: "Registration failed", Toast.LENGTH_SHORT).show()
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
    }
} 
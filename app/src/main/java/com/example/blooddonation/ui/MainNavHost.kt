package com.example.blooddonation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.blooddonation.models.Donor
import com.example.blooddonation.FirebaseHelper
import com.example.blooddonation.ui.LoadingScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainNavHost() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: "donate"

    var currentUserDonor by remember { mutableStateOf<Donor?>(null) }
    var showSettingsDialog by remember { mutableStateOf(false) }
    var isAvailable by remember { mutableStateOf(true) }
    var selectedLanguage by remember { mutableStateOf("English") }

    // Fetch current user donor data on first composition
    LaunchedEffect(Unit) {
        val uid = FirebaseHelper.auth.currentUser?.uid
        if (uid != null && uid.isNotEmpty()) {
            FirebaseHelper.getDonorByUid(uid) { donor ->
                currentUserDonor = donor
            }
        }
    }

    Scaffold(
        bottomBar = {
            BottomNavBar(selectedRoute = currentRoute) { route ->
                if (route != currentRoute) {
                    navController.navigate(route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "donate",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("donate") {
                DonateScreen(navController, userName = currentUserDonor?.name ?: "User")
            }
            composable("request_map") {
                RequestMapScreen()
            }
            composable("request") {
                RequestListScreen(
                    onCreateRequest = { navController.navigate("create_request") }
                )
            }
            composable("create_request") {
                CreateRequestScreen(
                    navController = navController,
                    onNavigateBack = { navController.popBackStack() },
                    onSubmitRequest = { request ->
                        navController.popBackStack()
                    }
                )
            }
            composable("history") {
                HistoryScreen(userName = currentUserDonor?.name ?: "User")
            }
            composable("profile") {
                val uid = currentUserDonor?.uid
                if (uid.isNullOrEmpty()) {
                    LoadingScreen()
                } else {
                    Column(modifier = Modifier.fillMaxSize()) {
                        ProfileScreen(uid)
                        OutlinedButton(
                            onClick = { navController.navigate("current_location_map") },
                            modifier = Modifier
                                .align(Alignment.CenterHorizontally)
                                .padding(top = 16.dp)
                        ) {
                            Icon(Icons.Default.LocationOn, contentDescription = "Location")
                            Spacer(Modifier.width(8.dp))
                            Text("Show My Location", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            composable("current_location_map") {
                CurrentLocationMapScreen()
            }
            composable("create_donate") {
                CreateDonateScreen(
                    navController = navController,
                    onNavigateBack = { navController.popBackStack() },
                    onSubmitDonation = { /* Optionally handle after submit */ }
                )
            }
        }
    }
} 
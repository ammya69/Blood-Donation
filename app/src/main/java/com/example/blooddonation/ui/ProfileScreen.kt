package com.example.blooddonation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.blooddonation.models.Donor
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.blooddonation.R
import com.example.blooddonation.FirebaseHelper
import com.example.blooddonation.ui.LoadingScreen

@Composable
fun ProfileScreen(uid: String) {
    var donor by remember { mutableStateOf<Donor?>(null) }
    var loading by remember { mutableStateOf(true) }

    LaunchedEffect(uid) {
        FirebaseHelper.getDonorByUid(uid) { donorData ->
            donor = donorData
            loading = false
        }
    }

    if (loading) {
        LoadingScreen()
    } else {
        donor?.let {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Red)
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Circular profile image
                Image(
                    painter = painterResource(id = R.drawable.image),
                    contentDescription = "Profile Image",
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "Profile",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(24.dp))
                Card(
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ProfileField(label = "Name", value = it.name.ifEmpty { "Not set" })
                        ProfileField(label = "Email", value = it.email.ifEmpty { "Not set" })
                        ProfileField(label = "Mobile Number", value = it.mobileNumber.ifEmpty { "Not set" })
                        ProfileField(label = "Date of Birth", value = it.dateOfBirth.ifEmpty { "Not set" })
                        ProfileField(label = "Blood Group", value = it.bloodGroup.ifEmpty { "Not set" })
                        ProfileField(label = "Weight", value = it.weight.ifEmpty { "Not set" })
                    }
                }
            }
        } ?: Text("Donor not found.", modifier = Modifier.padding(32.dp))
    }
}

@Composable
fun ProfileField(label: String, value: String) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = label, fontWeight = FontWeight.Medium, fontSize = 14.sp, color = MaterialTheme.colorScheme.primary)
        Text(text = value, fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
    }
}

 
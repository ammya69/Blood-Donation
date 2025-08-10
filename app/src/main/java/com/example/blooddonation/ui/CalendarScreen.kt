package com.example.blooddonation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendarScreen() {
    val today = Calendar.getInstance()
    var selectedDate by remember { mutableStateOf(today.clone() as Calendar) }
    val requests = listOf(
        Triple("2025-04-17", "O+", "Test 2 - KLN Hospital, 94.61 km"),
        Triple("2025-04-08", "A+", "Test 1 - ABC Hospital, 10.00 km")
    )
    
    // Get calendar information
    val calendar = Calendar.getInstance()
    calendar.set(Calendar.DAY_OF_MONTH, 1) // First day of month
    val daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)
    val firstDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK) - 1 // 0=Sunday
    
    val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    Scaffold(
        containerColor = Color.White
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(16.dp))
            Text("April 2025", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Spacer(Modifier.height(8.dp))
            // Simple calendar grid
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat").forEach {
                    Text(it, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f), fontSize = 14.sp)
                }
            }
            val calendarRows = ((daysInMonth + firstDayOfWeek) / 7) + 1
            Column {
                var day = 1
                for (row in 0 until calendarRows) {
                    Row(Modifier.fillMaxWidth()) {
                        for (col in 0..6) {
                            if ((row == 0 && col < firstDayOfWeek) || day > daysInMonth) {
                                Box(Modifier.weight(1f).height(36.dp)) {}
                            } else {
                                val thisDate = Calendar.getInstance().apply { 
                                    set(Calendar.DAY_OF_MONTH, day)
                                }
                                val thisDateString = dateFormat.format(thisDate.time)
                                val selectedDateString = dateFormat.format(selectedDate.time)
                                val isSelected = thisDateString == selectedDateString
                                val hasRequest = requests.any { it.first == thisDateString }
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(36.dp)
                                        .padding(2.dp)
                                        .background(
                                            when {
                                                isSelected -> Color(0xFFD32F2F)
                                                hasRequest -> Color(0xFFFFCDD2)
                                                else -> Color.Transparent
                                            },
                                            RoundedCornerShape(8.dp)
                                        )
                                        .clickable { 
                                            selectedDate = Calendar.getInstance().apply { 
                                                set(Calendar.DAY_OF_MONTH, day)
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        day.toString(),
                                        color = if (isSelected) Color.White else Color.Black,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                    )
                                }
                                day++
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            Text(
                "List of blood requests on ${SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(selectedDate.time)}",
                fontWeight = FontWeight.Bold,
                color = Color(0xFFD32F2F)
            )
            val selectedDateString = dateFormat.format(selectedDate.time)
            requests.filter { it.first == selectedDateString }.forEach { (date, bloodType, details) ->
                Card(
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(bloodType, color = Color(0xFFD32F2F), fontWeight = FontWeight.Bold, modifier = Modifier.width(48.dp))
                        Spacer(Modifier.width(8.dp))
                        Column(Modifier.weight(1f)) {
                            Text(details, fontWeight = FontWeight.Bold)
                        }
                        Text("94.61 km", color = Color(0xFFD32F2F), fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
} 
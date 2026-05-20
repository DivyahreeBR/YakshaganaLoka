package com.yakshaganaloka.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Radio
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Schedule : Screen("schedule", "Schedule", Icons.Default.CalendarMonth)
    object Map : Screen("map", "Map", Icons.Default.Map)
    object Artists : Screen("artists", "Artists", Icons.Default.People)
    object Radio : Screen("radio", "Radio", Icons.Default.Radio)
}

val bottomNavItems = listOf(
    Screen.Schedule,
    Screen.Map,
    Screen.Artists,
    Screen.Radio
)

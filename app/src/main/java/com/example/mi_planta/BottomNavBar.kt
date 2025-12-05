package com.example.mi_planta

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Spa
import androidx.navigation.NavController

@Composable
fun BottomNavBar(navController: NavController) {

    NavigationBar {
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("home") },
            icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
            label = { Text("Home") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("crecimiento") },
            icon = { Icon(Icons.Default.Spa, contentDescription = "Crecimiento") },
            label = { Text("Planta") }
        )
    }
}
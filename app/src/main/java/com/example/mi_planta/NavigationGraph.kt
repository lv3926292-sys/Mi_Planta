package com.example.mi_planta

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun NavigationGraph(navController: NavHostController, modifier: Modifier = Modifier) {


    val plantaViewModel: PlantaViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable("home") {
            PantallaPrincipal(viewModel = plantaViewModel)
        }

        composable("crecimiento") {
            PantallaCrecimiento(viewModel = plantaViewModel)
        }
    }
}
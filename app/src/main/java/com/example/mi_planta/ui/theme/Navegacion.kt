package com.example.mi_planta

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mi_planta.PlantaViewModel


enum class Pantallas {
    PRINCIPAL,
    CRECIMIENTO
}

@Composable
fun AppConNavegacion() {
    val plantaViewModel: PlantaViewModel = viewModel()
    var pantallaActual by remember { mutableStateOf(Pantallas.PRINCIPAL) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = pantallaActual == Pantallas.PRINCIPAL,
                    onClick = { pantallaActual = Pantallas.PRINCIPAL },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio") }
                )

                NavigationBarItem(
                    selected = pantallaActual == Pantallas.CRECIMIENTO,
                    onClick = { pantallaActual = Pantallas.CRECIMIENTO },
                    icon = { Icon(Icons.Default.Spa, contentDescription = "Planta") },
                    label = { Text("Crecimiento") }
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (pantallaActual) {
                Pantallas.PRINCIPAL -> PantallaPrincipal(plantaViewModel)
                Pantallas.CRECIMIENTO -> PantallaCrecimiento(plantaViewModel)
            }
        }
    }
}

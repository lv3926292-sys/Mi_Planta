package com.example.mi_planta

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PantallaPrincipal(viewModel: PlantaViewModel) {

    var input by remember { mutableStateOf("") }
    val tareas = viewModel.tareas

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.pixelwall),
            contentDescription = "Fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "🌱 Plantita Productiva",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2D5016)
            )

            Spacer(modifier = Modifier.height(32.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.9f)
                ),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    OutlinedTextField(
                        value = input,
                        onValueChange = { input = it },
                        label = { Text("Ingresa total de tareas") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF6B8E23),
                            unfocusedBorderColor = Color(0xFF8FBC8F),
                            focusedTextColor = Color(0xFF1A237E),
                            unfocusedTextColor = Color(0xFF1A237E)
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            val total = input.toIntOrNull()
                            if (total != null && total > 0) {
                                viewModel.generarTareas(total)
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF6B8E23)
                        )
                    ) {
                        Text("Generar tareas", fontSize = 16.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (tareas.isNotEmpty()) {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(bottom = 16.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    itemsIndexed(tareas) { index, tarea ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White.copy(alpha = 0.85f)
                            )
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(8.dp)
                            ) {
                                Checkbox(
                                    checked = tarea.completada,
                                    onCheckedChange = { checked ->
                                        tarea.completada = checked
                                        viewModel.actualizarEtapa()
                                    },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = Color(0xFF6B8E23)
                                    )
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                OutlinedTextField(
                                    value = tarea.texto,
                                    onValueChange = { tarea.texto = it },
                                    placeholder = { Text("Escribe tarea") },
                                    modifier = Modifier.weight(1f),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Color(0xFF6B8E23),
                                        unfocusedBorderColor = Color(0xFF8FBC8F),
                                        focusedTextColor = Color(0xFF1A237E),
                                        unfocusedTextColor = Color(0xFF1A237E)
                                    )
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF6B8E23).copy(alpha = 0.9f)
                    ),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Text(
                        modifier = Modifier.padding(16.dp),
                        text = "🌿 Etapa actual de la planta: ${viewModel.etapa.value} / 4",
                        fontSize = 16.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}
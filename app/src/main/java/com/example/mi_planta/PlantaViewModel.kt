package com.example.mi_planta

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlin.math.ceil

class PlantaViewModel : ViewModel() {

    val tareas = mutableStateListOf<Tarea>()
    val etapa = mutableStateOf(0)

    fun generarTareas(total: Int) {
        tareas.clear()
        repeat(total) { tareas.add(Tarea("")) }
        etapa.value = 0
    }

    fun actualizarEtapa() {
        val completadas = tareas.count { it.completada }
        etapa.value = ceil(completadas / (tareas.size / 4.0)).toInt().coerceAtMost(4)
    }
}

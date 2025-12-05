package com.example.mi_planta

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class Tarea(textoInicial: String) {
    var texto by mutableStateOf(textoInicial)
    var completada by mutableStateOf(false)
}

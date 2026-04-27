package com.example.proyectofinalconsumoapirestenjetpackcompose.data.model

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectofinalconsumoapirestenjetpackcompose.data.network.RetrofitClient
import kotlinx.coroutines.launch

/**
 * Lógica de Negocio: CocheViewModel
 * Clase encargada de gestionar el estado de la UI y la comunicación con el repositorio (API).
 * Proporciona:
 * - listaCoches: El listado completo obtenido de la API.
 * - listaCochesFiltrada: El listado filtrado por ID según la búsqueda del usuario.
 * - estaCargando y mensajeError: Estados para gestionar la respuesta de la red.
 */
class CocheViewModel : ViewModel() {
    var listaCoches by mutableStateOf<List<Coche>>(emptyList())
    var estaCargando by mutableStateOf(false)
    var mensajeError by mutableStateOf<String?>(null)
    var consultaBusqueda by mutableStateOf("")

    val listaCochesFiltrada: List<Coche>
        get() = if (consultaBusqueda.isEmpty()) {
            listaCoches
        } else {
            listaCoches.filter { it.id.toString().contains(consultaBusqueda) }
        }

    init {
        cargarCoches()
    }

    fun cargarCoches() {
        viewModelScope.launch {
            estaCargando = true
            mensajeError = null
            try {
                // Se usa RetrofitClient.apiService.getCars() que coincide con las definiciones actuales
                listaCoches = RetrofitClient.apiService.getCars().take(150)
            } catch (e: Exception) {
                mensajeError = "Error al conectar con el servidor: ${e.message}"
            } finally {
                estaCargando = false
            }
        }
    }
}

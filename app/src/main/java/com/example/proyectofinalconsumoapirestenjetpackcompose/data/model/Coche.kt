package com.example.proyectofinalconsumoapirestenjetpackcompose.data.model

import com.google.gson.annotations.SerializedName

/**
 * Modelo de Datos: Coche
 * Representa la entidad coche consumida desde la API genérica.
 * Mapea el campo 'title' de la API al atributo 'nombre' del modelo.
 * Contiene la lógica para generar la URL de la imagen basándose en el identificador único del elemento.
 */
data class Coche(
    val id: Int,
    @SerializedName("title")
    val nombre: String
) {
    // Genera la URL de la imagen automotriz basada en el ID
    fun obtenerImagenEstatica(): String {
        return "https://static.photos/automotive/640x360/$id"
    }
}

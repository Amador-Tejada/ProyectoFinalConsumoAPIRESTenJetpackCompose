package com.example.proyectofinalconsumoapirestenjetpackcompose.data.network

import com.example.proyectofinalconsumoapirestenjetpackcompose.data.model.Coche
import retrofit2.http.GET

/**
 * Interfaz de Red: CarApiService
 * Define los puntos de acceso (endpoints) de la API REST utilizando Retrofit.
 * El método getCars obtiene una lista de objetos que se mapearán a la clase Coche.
 */
interface CarApiService {
    @GET("photos")
    suspend fun getCars(): List<Coche>
}

package com.example.proyectofinalconsumoapirestenjetpackcompose.data.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Cliente de Red: RetrofitClient
 * Objeto Singleton que configura la instancia de Retrofit para toda la aplicación.
 * Define la URL base de la API (JSONPlaceholder) y el conversor de JSON (Gson).
 * Proporciona acceso perezoso (lazy) al servicio de la API.
 */
object RetrofitClient {
    private const val BASE_URL = "https://jsonplaceholder.typicode.com/"

    val apiService: CarApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CarApiService::class.java)
    }
}

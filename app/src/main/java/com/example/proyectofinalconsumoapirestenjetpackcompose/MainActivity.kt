package com.example.proyectofinalconsumoapirestenjetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyectofinalconsumoapirestenjetpackcompose.data.model.CocheViewModel
import com.example.proyectofinalconsumoapirestenjetpackcompose.data.model.PantallaListaCoches
import com.example.proyectofinalconsumoapirestenjetpackcompose.ui.theme.ProyectoFinalConsumoAPIRESTEnJetpackComposeTheme

/**
 * Punto de entrada de la aplicación: MainActivity
 * Configura el contenido de la actividad utilizando Jetpack Compose.
 * Establece el tema de la aplicación y carga la pantalla principal de la galería de coches.
 * Instancia el ViewModel necesario para la gestión de datos mediante el proveedor de ViewModels de Compose.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ProyectoFinalConsumoAPIRESTEnJetpackComposeTheme {
                val vistaModeloCoche: CocheViewModel = viewModel()
                PantallaListaCoches(vistaModeloCoche)
            }
        }
    }
}

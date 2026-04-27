package com.example.proyectofinalconsumoapirestenjetpackcompose.data.model

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

/**
 * Pantalla Principal: PantallaListaCoches
 * Esta pantalla muestra una galería de imágenes de coches en una cuadrícula (LazyVerticalGrid).
 * Incluye una barra de búsqueda para filtrar los coches por su Identificador (ID).
 * Gestiona tres estados principales:
 * 1. Cargando: Muestra un indicador de progreso circular.
 * 2. Error: Muestra el mensaje de error y un botón para reintentar la carga.
 * 3. Éxito: Muestra la lista de coches filtrada con sus imágenes correspondientes.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaListaCoches(viewModel: CocheViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Galería de Coches") })
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            OutlinedTextField(
                value = viewModel.consultaBusqueda,
                onValueChange = { viewModel.consultaBusqueda = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                placeholder = { Text("Buscar por ID...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            if (viewModel.estaCargando) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else if (viewModel.mensajeError != null) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = viewModel.mensajeError!!, color = MaterialTheme.colorScheme.error)
                    Button(onClick = { viewModel.cargarCoches() }) {
                        Text("Reintentar")
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(viewModel.listaCochesFiltrada) { coche ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            AsyncImage(
                                model = coche.obtenerImagenEstatica(),
                                contentDescription = coche.nombre,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }
                }
            }
        }
    }
}

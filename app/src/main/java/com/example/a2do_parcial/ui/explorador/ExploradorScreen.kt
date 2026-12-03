package com.example.a2do_parcial.ui.explorador

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ExploradorScreen(viewModel: ExploradorViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Explorador", style = MaterialTheme.typography.headlineMedium)
                Button(onClick = viewModel::cargarDatos, enabled = !uiState.cargando) {
                    Text("Actualizar")
                }
                if (uiState.cargando) {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                }
                uiState.error?.let {
                    Text(it, color = MaterialTheme.colorScheme.error)
                }
            }
        }
        item {
            Text("Productos", style = MaterialTheme.typography.titleLarge)
        }
        items(uiState.productos, key = { "producto-${it.id}" }) { producto ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(producto.nombre, style = MaterialTheme.typography.titleMedium)
                    Text(producto.categoria)
                }
            }
        }
        item {
            Text("Publicaciones", style = MaterialTheme.typography.titleLarge)
        }
        items(uiState.publicaciones, key = { "publicacion-${it.id}" }) { publicacion ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(publicacion.titulo, style = MaterialTheme.typography.titleMedium)
                    Text(publicacion.contenido)
                }
            }
        }
    }
}

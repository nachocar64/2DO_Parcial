package com.example.a2do_parcial.ui.explorador

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun ExploradorScreen(viewModel: ExploradorViewModel, onAbrirMercado: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()

    Column {
        Text("Explorador")
        Text("Productos: ${uiState.productos.size}")
        Button(onClick = onAbrirMercado) {
            Text("Ir a Mercado")
        }
    }
}

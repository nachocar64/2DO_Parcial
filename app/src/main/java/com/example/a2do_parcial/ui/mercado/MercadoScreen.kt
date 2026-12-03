package com.example.a2do_parcial.ui.mercado

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun MercadoScreen(viewModel: MercadoViewModel, onAbrirExplorador: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()

    Column {
        Text("Mercado")
        Text("Productos: ${uiState.productos.size}")
        Button(onClick = onAbrirExplorador) {
            Text("Ir a Explorador")
        }
    }
}

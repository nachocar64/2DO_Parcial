package com.example.a2do_parcial.ui.mercado

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import java.text.NumberFormat

@Composable
fun MercadoScreen(viewModel: MercadoViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val monedas = remember { listOf("EUR", "BOB") }
    val tasas = remember(uiState.tiposCambio) { uiState.tiposCambio.associateBy { it.monedaDestino } }
    val importe = remember {
        NumberFormat.getNumberInstance().apply {
            minimumFractionDigits = 2
            maximumFractionDigits = 2
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Mercado", style = MaterialTheme.typography.headlineMedium)
                Button(onClick = viewModel::cargarDatos, enabled = !uiState.cargando) {
                    Text("Actualizar")
                }
                if (uiState.cargando) {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                }
                uiState.error?.let {
                    Text(it, color = MaterialTheme.colorScheme.error)
                    if (uiState.productos.isNotEmpty() || uiState.tiposCambio.isNotEmpty()) {
                        Text("Los datos guardados podrían estar desactualizados.")
                    }
                }
            }
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Tipos de cambio", style = MaterialTheme.typography.titleLarge)
                for (moneda in monedas) {
                    val tasa = tasas[moneda]
                    if (tasa != null) {
                        Text("1 USD = ${tasa.tasa} $moneda · ${tasa.fecha}")
                    } else if (!uiState.cargando) {
                        Text("$moneda · Conversión no disponible")
                    }
                }
            }
        }
        item {
            Text("Productos", style = MaterialTheme.typography.titleLarge)
        }
        items(uiState.productos, key = { it.id }) { producto ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    AsyncImage(
                        model = producto.imagenUrl,
                        contentDescription = null,
                        modifier = Modifier.size(80.dp),
                        contentScale = ContentScale.Fit,
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(producto.nombre, style = MaterialTheme.typography.titleMedium)
                        Text(producto.categoria, style = MaterialTheme.typography.bodySmall)
                        Text("${importe.format(producto.precioUsd)} USD")
                        for (moneda in monedas) {
                            val tasa = tasas[moneda]
                            if (tasa != null) {
                                Text("${importe.format(producto.precioUsd * tasa.tasa)} $moneda")
                            } else if (!uiState.cargando) {
                                Text("$moneda · Conversión no disponible")
                            }
                        }
                    }
                }
            }
        }
    }
}

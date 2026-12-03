package com.example.a2do_parcial.ui.mercado

import com.example.a2do_parcial.model.Producto
import com.example.a2do_parcial.model.TipoCambio

data class MercadoUiState(
    val productos: List<Producto> = emptyList(),
    val tiposCambio: List<TipoCambio> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null,
)

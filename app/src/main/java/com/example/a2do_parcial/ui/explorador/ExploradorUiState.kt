package com.example.a2do_parcial.ui.explorador

import com.example.a2do_parcial.model.Producto
import com.example.a2do_parcial.model.Publicacion

data class ExploradorUiState(
    val productos: List<Producto> = emptyList(),
    val publicaciones: List<Publicacion> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null,
)

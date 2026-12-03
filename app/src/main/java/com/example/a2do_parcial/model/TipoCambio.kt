package com.example.a2do_parcial.model

data class TipoCambio(
    val fecha: String,
    val monedaBase: String,
    val monedaDestino: String,
    val tasa: Double,
)

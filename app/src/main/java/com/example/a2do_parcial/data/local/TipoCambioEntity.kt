package com.example.a2do_parcial.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "TIPOS_CAMBIO")
data class TipoCambioEntity(
    @PrimaryKey val monedaDestino: String,
    val monedaBase: String,
    val fecha: String,
    val tasa: Double,
)

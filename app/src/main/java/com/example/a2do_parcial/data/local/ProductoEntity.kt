package com.example.a2do_parcial.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "productos")
data class ProductoEntity(
    @PrimaryKey val id: Int,
    val nombre: String,
    val precioUsd: Double,
    val categoria: String,
    val imagenUrl: String,
)

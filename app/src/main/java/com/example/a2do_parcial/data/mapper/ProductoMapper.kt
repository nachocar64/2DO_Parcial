package com.example.a2do_parcial.data.mapper

import com.example.a2do_parcial.data.remote.dummyjson.ProductDto
import com.example.a2do_parcial.model.Producto

object ProductoMapper {
    fun aModelo(dto: ProductDto): Producto = Producto(
        id = dto.id,
        nombre = dto.title,
        precioUsd = dto.price,
        categoria = dto.category,
        imagenUrl = dto.thumbnail,
    )
}

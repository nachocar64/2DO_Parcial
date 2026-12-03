package com.example.a2do_parcial.data.mapper

import com.example.a2do_parcial.data.local.ProductoEntity
import com.example.a2do_parcial.data.local.TipoCambioEntity
import com.example.a2do_parcial.model.Producto
import com.example.a2do_parcial.model.TipoCambio

object LocalMapper {
    fun aEntidadProducto(producto: Producto): ProductoEntity = ProductoEntity(
        id = producto.id,
        nombre = producto.nombre,
        precioUsd = producto.precioUsd,
        categoria = producto.categoria,
        imagenUrl = producto.imagenUrl,
    )

    fun aModeloProducto(entity: ProductoEntity): Producto = Producto(
        id = entity.id,
        nombre = entity.nombre,
        precioUsd = entity.precioUsd,
        categoria = entity.categoria,
        imagenUrl = entity.imagenUrl,
    )

    fun aEntidadTipoCambio(tipoCambio: TipoCambio): TipoCambioEntity = TipoCambioEntity(
        monedaDestino = tipoCambio.monedaDestino,
        monedaBase = tipoCambio.monedaBase,
        fecha = tipoCambio.fecha,
        tasa = tipoCambio.tasa,
    )

    fun aModeloTipoCambio(entity: TipoCambioEntity): TipoCambio = TipoCambio(
        monedaDestino = entity.monedaDestino,
        monedaBase = entity.monedaBase,
        fecha = entity.fecha,
        tasa = entity.tasa,
    )
}

package com.example.a2do_parcial.data.repository

import com.example.a2do_parcial.data.local.ProductoDao
import com.example.a2do_parcial.data.local.TipoCambioDao
import com.example.a2do_parcial.data.mapper.LocalMapper
import com.example.a2do_parcial.data.remote.dummyjson.DummyJsonApiService
import com.example.a2do_parcial.data.remote.frankfurter.FrankfurterApiService
import com.example.a2do_parcial.model.Producto
import com.example.a2do_parcial.model.TipoCambio
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map

class MercadoRepository(
    private val productosApi: DummyJsonApiService,
    private val tiposCambioApi: FrankfurterApiService,
    private val productoDao: ProductoDao?,
    private val tipoCambioDao: TipoCambioDao?,
) {
    suspend fun obtenerProductos(): List<Producto> =
        TODO("Integrar la consulta de productos y ProductoMapper")

    suspend fun obtenerTiposCambio(): List<TipoCambio> =
        TODO("Integrar la consulta de tipos de cambio y TipoCambioMapper")

    fun observarProductos(): Flow<List<Producto>> =
        productoDao?.observarTodos()?.map { it.map(LocalMapper::aModeloProducto) }
            ?: flowOf(emptyList())

    fun observarTiposCambio(): Flow<List<TipoCambio>> =
        tipoCambioDao?.observarTodos()?.map { it.map(LocalMapper::aModeloTipoCambio) }
            ?: flowOf(emptyList())

    suspend fun actualizarCache(): Unit =
        TODO("Actualizar la caché de productos y tipos de cambio")
}

package com.example.a2do_parcial.data.repository

import com.example.a2do_parcial.data.local.ProductoDao
import com.example.a2do_parcial.data.local.TipoCambioDao
import com.example.a2do_parcial.data.mapper.LocalMapper
import com.example.a2do_parcial.data.mapper.ProductoMapper
import com.example.a2do_parcial.data.mapper.TipoCambioMapper
import com.example.a2do_parcial.data.remote.RetrofitClient
import com.example.a2do_parcial.data.remote.dummyjson.DummyJsonApiService
import com.example.a2do_parcial.data.remote.frankfurter.FrankfurterApiService
import com.example.a2do_parcial.model.Producto
import com.example.a2do_parcial.model.TipoCambio
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map

class MercadoRepository(
    private val productosApi: DummyJsonApiService = RetrofitClient.dummyJsonApiService,
    private val tiposCambioApi: FrankfurterApiService = RetrofitClient.frankfurterApiService,
    private val productoDao: ProductoDao? = null,
    private val tipoCambioDao: TipoCambioDao? = null,
) {
    suspend fun obtenerProductos(): List<Producto> =
        productosApi.obtenerProductos().products.map(ProductoMapper::aModelo)

    suspend fun obtenerTiposCambio(): List<TipoCambio> =
        tiposCambioApi.obtenerTiposCambio()
            .map(TipoCambioMapper::aModelo)
            .filter { it.monedaBase == "USD" && (it.monedaDestino == "EUR" || it.monedaDestino == "BOB") }

    fun observarProductos(): Flow<List<Producto>> =
        productoDao?.observarTodos()?.map { it.map(LocalMapper::aModeloProducto) }
            ?: flowOf(emptyList())

    fun observarTiposCambio(): Flow<List<TipoCambio>> =
        tipoCambioDao?.observarTodos()?.map { it.map(LocalMapper::aModeloTipoCambio) }
            ?: flowOf(emptyList())

    suspend fun actualizarCache(): Unit =
        TODO("Actualizar la caché de productos y tipos de cambio")
}

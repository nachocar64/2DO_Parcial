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
        checkNotNull(productoDao).observarTodos()
            .map { entidades -> entidades.map(LocalMapper::aModeloProducto) }

    fun observarTiposCambio(): Flow<List<TipoCambio>> =
        checkNotNull(tipoCambioDao).observarTodos()
            .map { entidades -> entidades.map(LocalMapper::aModeloTipoCambio) }

    suspend fun actualizarCache() {
        val productosLocales = checkNotNull(productoDao)
        val tiposCambioLocales = checkNotNull(tipoCambioDao)

        val productos = obtenerProductos()
        val tiposCambio = obtenerTiposCambio()
            .groupBy { it.monedaDestino }
            .mapValues { (_, tasas) -> tasas.maxBy { it.fecha } }

        require(productos.isNotEmpty()) { "La respuesta de productos está vacía" }
        require(productos.all { it.precioUsd.isFinite() && it.precioUsd >= 0.0 }) {
            "La respuesta contiene precios inválidos"
        }
        require(listOf("EUR", "BOB").all { moneda ->
            tiposCambio[moneda]?.let { it.tasa.isFinite() && it.tasa > 0.0 } == true
        }) { "Faltan tasas válidas para EUR y BOB" }

        val entidadesProducto = productos.map(LocalMapper::aEntidadProducto)
        val entidadesTipoCambio = tiposCambio.values.map(LocalMapper::aEntidadTipoCambio)
        productosLocales.reemplazarTodos(entidadesProducto)
        tiposCambioLocales.reemplazarTodos(entidadesTipoCambio)
    }
}

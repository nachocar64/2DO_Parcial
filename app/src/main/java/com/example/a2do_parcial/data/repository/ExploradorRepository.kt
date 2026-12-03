package com.example.a2do_parcial.data.repository

import com.example.a2do_parcial.data.mapper.ProductoMapper
import com.example.a2do_parcial.data.mapper.PublicacionMapper
import com.example.a2do_parcial.data.remote.RetrofitClient
import com.example.a2do_parcial.data.remote.dummyjson.DummyJsonApiService
import com.example.a2do_parcial.data.remote.jsonplaceholder.JsonPlaceholderApiService
import com.example.a2do_parcial.model.Producto
import com.example.a2do_parcial.model.Publicacion

class ExploradorRepository(
    private val productosApi: DummyJsonApiService = RetrofitClient.dummyJsonApiService,
    private val publicacionesApi: JsonPlaceholderApiService = RetrofitClient.jsonPlaceholderApiService,
) {
    suspend fun obtenerProductos(): List<Producto> =
        productosApi.obtenerProductos().products.map(ProductoMapper::aModelo)

    suspend fun obtenerPublicaciones(): List<Publicacion> =
        publicacionesApi.obtenerPublicaciones().map(PublicacionMapper::aModelo)
}

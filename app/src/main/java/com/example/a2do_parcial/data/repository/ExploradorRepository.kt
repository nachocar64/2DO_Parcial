package com.example.a2do_parcial.data.repository

import com.example.a2do_parcial.data.remote.dummyjson.DummyJsonApiService
import com.example.a2do_parcial.data.remote.jsonplaceholder.JsonPlaceholderApiService
import com.example.a2do_parcial.model.Producto
import com.example.a2do_parcial.model.Publicacion

class ExploradorRepository(
    private val productosApi: DummyJsonApiService,
    private val publicacionesApi: JsonPlaceholderApiService,
) {
    suspend fun obtenerProductos(): List<Producto> =
        TODO("Integrar la consulta de productos y ProductoMapper")

    suspend fun obtenerPublicaciones(): List<Publicacion> =
        TODO("Integrar la consulta de publicaciones y PublicacionMapper")
}

package com.example.a2do_parcial.data.remote.dummyjson

import retrofit2.http.GET

interface DummyJsonApiService {
    @GET("products")
    suspend fun obtenerProductos(): ProductResponseDto
}

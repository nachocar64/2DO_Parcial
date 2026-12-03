package com.example.a2do_parcial.data.remote.jsonplaceholder

import retrofit2.http.GET

interface JsonPlaceholderApiService {
    @GET("posts")
    suspend fun obtenerPublicaciones(): List<PostDto>
}

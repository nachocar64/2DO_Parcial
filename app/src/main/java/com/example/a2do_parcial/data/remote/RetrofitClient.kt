package com.example.a2do_parcial.data.remote

import com.example.a2do_parcial.data.remote.dummyjson.DummyJsonApiService
import com.example.a2do_parcial.data.remote.frankfurter.FrankfurterApiService
import com.example.a2do_parcial.data.remote.jsonplaceholder.JsonPlaceholderApiService
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private val clienteHttp: OkHttpClient = OkHttpClient()

    val dummyJsonApiService: DummyJsonApiService by lazy {
        createRetrofit("https://dummyjson.com/").create(DummyJsonApiService::class.java)
    }
    val frankfurterApiService: FrankfurterApiService by lazy {
        createRetrofit("https://api.frankfurter.dev/v2/").create(FrankfurterApiService::class.java)
    }
    val jsonPlaceholderApiService: JsonPlaceholderApiService by lazy {
        createRetrofit("https://jsonplaceholder.typicode.com/")
            .create(JsonPlaceholderApiService::class.java)
    }

    private fun createRetrofit(baseUrl: String): Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(clienteHttp)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
}

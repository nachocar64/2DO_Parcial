package com.example.a2do_parcial.data.remote.frankfurter

import retrofit2.http.GET

interface FrankfurterApiService {
    @GET("rates?base=USD&quotes=EUR,BOB")
    suspend fun obtenerTiposCambio(): List<RateDto>
}

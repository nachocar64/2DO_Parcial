package com.example.a2do_parcial.data.remote.frankfurter

import retrofit2.http.GET

interface FrankfurterApiService {
    @GET("v2/rates?base=USD")
    suspend fun obtenerTiposCambio(): List<RateDto>
}

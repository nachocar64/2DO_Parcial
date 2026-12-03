package com.example.a2do_parcial.data.mapper

import com.example.a2do_parcial.data.remote.frankfurter.RateDto
import com.example.a2do_parcial.model.TipoCambio

object TipoCambioMapper {
    fun aModelo(dto: RateDto): TipoCambio = TipoCambio(
        fecha = dto.date,
        monedaBase = dto.base,
        monedaDestino = dto.quote,
        tasa = dto.rate,
    )
}

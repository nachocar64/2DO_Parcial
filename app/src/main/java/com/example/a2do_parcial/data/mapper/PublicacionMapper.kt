package com.example.a2do_parcial.data.mapper

import com.example.a2do_parcial.data.remote.jsonplaceholder.PostDto
import com.example.a2do_parcial.model.Publicacion

object PublicacionMapper {
    fun aModelo(dto: PostDto): Publicacion = Publicacion(
        id = dto.id,
        usuarioId = dto.userId,
        titulo = dto.title,
        contenido = dto.body,
    )
}

package com.sena.nuevoxd.data.remote.dto

import com.sena.nuevoxd.domain.model.pokemon
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class PokemonDto(
    @Json(name = "name")
    val name: String,
    @Json(name = "url")
    val url: String
)

@JsonClass(generateAdapter = true)
data class PokemonListResponseDto(
    @Json(name = "results")
    val results: List<PokemonDto>
)

fun PokemonDto.toDomain(): pokemon{
    return pokemon(
        name = name,
        url = url
    )
}
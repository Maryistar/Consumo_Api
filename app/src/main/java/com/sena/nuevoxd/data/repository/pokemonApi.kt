package com.sena.nuevoxd.data.repository

import com.sena.nuevoxd.data.remote.dto.PokemonListResponseDto
import retrofit2.http.GET

interface PokemonApi {



    @GET(value="pokemon")
    suspend fun getPokemon(): PokemonListResponseDto
}
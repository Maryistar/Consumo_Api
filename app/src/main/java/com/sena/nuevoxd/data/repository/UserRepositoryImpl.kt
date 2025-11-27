package com.sena.nuevoxd.data.repository

import com.sena.nuevoxd.data.remote.dto.toDomain
import com.sena.nuevoxd.domain.model.pokemon
import com.sena.nuevoxd.domain.repository.pokemonRepository
import jakarta.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val pokemonApi: PokemonApi
) : pokemonRepository{
    override suspend fun getpokemon(): List<pokemon>{
        val response = pokemonApi.getPokemon()
        return response.results.map { it.toDomain() }
    }
}
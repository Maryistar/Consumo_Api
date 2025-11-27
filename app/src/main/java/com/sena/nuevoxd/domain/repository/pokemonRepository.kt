package com.sena.nuevoxd.domain.repository
import com.sena.nuevoxd.domain.model.pokemon

interface pokemonRepository {
    suspend fun getpokemon(): List<pokemon>
}

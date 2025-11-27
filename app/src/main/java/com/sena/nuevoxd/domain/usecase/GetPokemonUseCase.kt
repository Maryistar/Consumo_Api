package com.sena.nuevoxd.domain.usecase

import com.sena.nuevoxd.domain.model.pokemon
import com.sena.nuevoxd.domain.repository.pokemonRepository
import javax.inject.Inject

class GetPokemonUseCase @Inject constructor(
    private val pokemonRepository: pokemonRepository
) {

    suspend operator fun invoke(): List<pokemon> {
        return pokemonRepository.getpokemon()
    }
}
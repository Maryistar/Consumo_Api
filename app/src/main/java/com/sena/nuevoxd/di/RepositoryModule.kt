package com.sena.nuevoxd.di

import com.sena.nuevoxd.data.repository.PokemonApi
import com.sena.nuevoxd.data.repository.UserRepositoryImpl
import com.sena.nuevoxd.domain.repository.pokemonRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun providePokemonRepository(
        userRepositoryImpl: UserRepositoryImpl
    ): pokemonRepository {
        return userRepositoryImpl
    }
}
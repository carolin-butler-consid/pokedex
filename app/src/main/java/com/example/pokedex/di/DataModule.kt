package com.example.pokedex.di

import com.example.pokedex.repository.PokedexRepository
import com.example.pokedex.repository.PokedexRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal interface DataModule {

    @Binds
    fun bindsPokedexRepository(repositoryImpl: PokedexRepositoryImpl): PokedexRepository
}
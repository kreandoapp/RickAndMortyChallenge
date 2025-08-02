package com.kreandoapp.rickandmortychallenge.di

import com.kreandoapp.rickandmortychallenge.data.repositories.CharacterRepositoryImpl
import com.kreandoapp.rickandmortychallenge.domain.repositories.CharacterRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class RepositoriesModule {

    @Binds
    abstract fun bindCharacterRepository(impl: CharacterRepositoryImpl): CharacterRepository
}
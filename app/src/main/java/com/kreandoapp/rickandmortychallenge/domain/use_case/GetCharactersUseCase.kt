package com.kreandoapp.rickandmortychallenge.domain.use_case

import com.kreandoapp.rickandmortychallenge.data.ResultState
import com.kreandoapp.rickandmortychallenge.domain.model.Characters

import com.kreandoapp.rickandmortychallenge.domain.repositories.CharacterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    operator fun invoke(page: Int = 1, name: String? = null): Flow<ResultState<List<Characters>>> {
        return repository.getCharacters(page,name)
    }
}
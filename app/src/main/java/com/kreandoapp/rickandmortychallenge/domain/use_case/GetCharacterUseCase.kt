package com.kreandoapp.rickandmortychallenge.domain.use_case


import com.kreandoapp.rickandmortychallenge.data.ResultState
import com.kreandoapp.rickandmortychallenge.domain.model.CharacterModel
import com.kreandoapp.rickandmortychallenge.domain.repositories.CharacterRepository
import javax.inject.Inject

class GetCharacterUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(id: Int): ResultState<CharacterModel> {
        return repository.getCharacter(id)
    }
}
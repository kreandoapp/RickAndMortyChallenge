package com.kreandoapp.rickandmortychallenge.domain.repositories

import com.kreandoapp.rickandmortychallenge.domain.model.Characters
import kotlinx.coroutines.flow.Flow
import com.kreandoapp.rickandmortychallenge.data.ResultState
import com.kreandoapp.rickandmortychallenge.domain.model.CharacterModel

interface CharacterRepository {

    fun getCharacters(page: Int, name: String?): Flow<ResultState<List<Characters>>>

    suspend fun getCharacter(id: Int): ResultState<CharacterModel>

}
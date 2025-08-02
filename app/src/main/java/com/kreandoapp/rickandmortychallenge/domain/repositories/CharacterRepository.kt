package com.kreandoapp.rickandmortychallenge.domain.repositories


import com.kreandoapp.rickandmortychallenge.domain.model.Characters
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {

    fun getCharacters(page: Int, name: String?): Flow<Result<List<Characters>>>

    suspend fun getCharacter(id: Int): Result<Character>

}
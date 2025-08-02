package com.kreandoapp.rickandmortychallenge.data.repositories


import com.kreandoapp.rickandmortychallenge.data.source.remote.RickAndMortyApi
import com.kreandoapp.rickandmortychallenge.data.source.remote.dto.toCharacter
import com.kreandoapp.rickandmortychallenge.data.source.remote.dto.toListCharacters
import com.kreandoapp.rickandmortychallenge.domain.model.CharacterModel

import com.kreandoapp.rickandmortychallenge.domain.model.Characters
import com.kreandoapp.rickandmortychallenge.domain.repositories.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import java.lang.Exception
import javax.inject.Inject

import com.kreandoapp.rickandmortychallenge.data.ResultState

class CharacterRepositoryImpl @Inject constructor(
    private val api: RickAndMortyApi
): CharacterRepository{
    override fun getCharacters(
        page: Int,
        name: String?
    ): Flow<ResultState<List<Characters>>> = flow {
        emit(ResultState.Loading())
        try {
            val response = api.getCharacters(page,name).toListCharacters()
            emit(ResultState.Success(response))
        } catch (e: HttpException) {
            emit(ResultState.Error(
                message = "Oops, something went wrong",
                data = null
            ))
        } catch (e: IOException) {
            emit(ResultState.Error(
                message = "Couldn't reach server, check your internet connection",
                data = null
            ))
        }
    }


    override suspend fun getCharacter(id: Int): ResultState<CharacterModel> {
        val response = try {
            api.getCharacter(id)
        } catch (e: Exception) {
            return ResultState.Error("An unknown error occurred")
        }
        return ResultState.Success(response.toCharacter())
    }
}
package com.kreandoapp.rickandmortychallenge.data.repositories

import com.kreandoapp.rickandmortychallenge.data.Result
import com.kreandoapp.rickandmortychallenge.data.source.remote.RickAndMortyApi
import com.kreandoapp.rickandmortychallenge.data.source.remote.dto.toCharacter
import com.kreandoapp.rickandmortychallenge.data.source.remote.dto.toListCharacters
import com.kreandoapp.rickandmortychallenge.domain.model.Character
import com.kreandoapp.rickandmortychallenge.domain.model.Characters
import com.kreandoapp.rickandmortychallenge.domain.repositories.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import java.lang.Exception
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: RickAndMortyApi
): CharacterRepository{
    override fun getCharacters(
        page: Int,
        name: String?
    ): Flow<Result<List<Characters>>> = flow {
        emit(Result.Loading())
        try {
            val response = api.getCharacters(page,name).toListCharacters()
            emit(Result.Success(response))
        } catch (e: HttpException) {
            emit(Result.Error(
                message = "Oops, something went wrong",
                data = null
            ))
        } catch (e: IOException) {
            emit(Result.Error(
                message = "Couldn't reach server, check your internet connection",
                data = null
            ))
        }
    }


    override suspend fun getCharacter(id: Int): Result<Character> {
        val response = try {
            api.getCharacter(id)
        } catch (e: Exception) {
            return Result.Error("An unknown error occurred")
        }
        return Result.Success(response.toCharacter())
    }
}
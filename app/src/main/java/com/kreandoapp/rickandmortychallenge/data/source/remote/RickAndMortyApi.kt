package com.kreandoapp.rickandmortychallenge.data.source.remote

import com.kreandoapp.rickandmortychallenge.data.source.remote.dto.CharacterDto
import com.kreandoapp.rickandmortychallenge.data.source.remote.dto.CharactersDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RickAndMortyApi {

    @GET("character/")
    suspend fun getCharacters(
        @Query("page") page: Int,
        @Query("name") name: String? = null
    ): CharactersDto

    @GET("character/{id}")
    suspend fun getCharacter(
        @Path("id") id: Int
    ): CharacterDto
}
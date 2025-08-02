package com.kreandoapp.rickandmortychallenge.domain.model

import com.kreandoapp.rickandmortychallenge.data.source.remote.dto.Location
import com.kreandoapp.rickandmortychallenge.data.source.remote.dto.Origin

data class CharacterModel(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val origin: Origin,
    val location: Location,
    val image: String
)

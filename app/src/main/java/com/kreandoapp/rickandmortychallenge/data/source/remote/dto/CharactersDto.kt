package com.kreandoapp.rickandmortychallenge.data.source.remote.dto

import com.kreandoapp.rickandmortychallenge.domain.model.Characters


data class CharactersDto(
    val info: Info,
    val results: List<ResultDto>
)

fun CharactersDto.toListCharacters(): List<Characters> {
    val resultEntries = results.mapIndexed { _, entries ->
        Characters(
            id = entries.id,
            name = entries.name,
            specie = entries.species,
            image = entries.image,
            status = entries.status
        )
    }
    return resultEntries
}
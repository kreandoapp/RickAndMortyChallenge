package com.kreandoapp.rickandmortychallenge.ui.detail

import com.kreandoapp.rickandmortychallenge.domain.model.CharacterModel

data class DetailState(
    val character: CharacterModel? = null,
    val isLoading: Boolean = false
)
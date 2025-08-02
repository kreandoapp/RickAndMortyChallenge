package com.kreandoapp.rickandmortychallenge.ui.home

import com.kreandoapp.rickandmortychallenge.domain.model.Characters

data class HomeState(
    val characters: List<Characters> = emptyList(),
    val showPrevious: Boolean = false,
    val showNext: Boolean = false,
    val isLoading: Boolean = false
)

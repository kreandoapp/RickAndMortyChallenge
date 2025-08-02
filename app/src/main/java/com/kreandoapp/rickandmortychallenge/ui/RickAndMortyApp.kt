package com.kreandoapp.rickandmortychallenge.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController
import com.example.rickandmorty.ui.RickAndMortyActions
import com.kreandoapp.rickandmortychallenge.ui.theme.RickAndMortyChallengeTheme


@Composable
fun RickAndMortyApp() {
    RickAndMortyChallengeTheme {
        val navController = rememberNavController()
        val navigationActions = remember(navController) {
            RickAndMortyActions(navController)
        }

        RickAndMortyNavGraph(
            navController = navController,
            navigateToHome = navigationActions.navigateToHome,
            navigateToDetail = navigationActions.navigateToDetail
        )
    }
}
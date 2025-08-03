package com.kreandoapp.rickandmortychallenge.ui.home

import app.cash.turbine.test
import com.kreandoapp.rickandmortychallenge.data.ResultState
import com.kreandoapp.rickandmortychallenge.domain.model.Characters
import com.kreandoapp.rickandmortychallenge.domain.use_case.GetCharactersUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class HomeViewModelTest {

    @OptIn(ExperimentalCoroutinesApi::class)
    private val testDispatcher = UnconfinedTestDispatcher()

    private lateinit var getCharactersUseCase: GetCharactersUseCase
    private lateinit var viewModel: HomeViewModel

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        getCharactersUseCase = mockk()
        viewModel = HomeViewModel(getCharactersUseCase)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `getCharacters emits Loading and then Success updates state`() = runTest {
        // given
        val characters = listOf(Characters(1, "Rick", "Human", "foto", ""))
        val flow = flow {
            emit(ResultState.Loading())
            emit(ResultState.Success(characters))
        }

        coEvery { getCharactersUseCase.invoke(1, null) } returns flow

        viewModel = HomeViewModel(getCharactersUseCase) // Crear después del mock

        // when
        viewModel.getCharacters(increase = null)

        // Avanzar corrutinas
        advanceUntilIdle()

        // then
        assertEquals(characters, viewModel.state.characters)
        assertEquals(false, viewModel.state.isLoading)
        assertEquals(false, viewModel.state.showPrevious)
        assertEquals(true, viewModel.state.showNext)
    }

    @Test
    fun `getCharacters emits Error updates state and sends UIEvent`() = runTest {
        val errorMsg = "Network error"
        val flow = flow {
            emit(ResultState.Loading())
            emit(ResultState.Error<List<Characters>>(errorMsg))
        }

        coEvery { getCharactersUseCase.invoke(any(), any()) } returns flow

        // Observamos eventos con Turbine
        viewModel.eventFlow.test {
            viewModel.getCharacters()

            advanceUntilIdle()

            // El estado debe reflejar que ya no está cargando
            assertEquals(false, viewModel.state.isLoading)

            // Recibimos evento ShowSnackBar con mensaje de error
            val event = awaitItem()
            assertTrue(event is HomeViewModel.UIEvent.ShowSnackBar)
            assertEquals(errorMsg, (event as HomeViewModel.UIEvent.ShowSnackBar).message)

            cancelAndConsumeRemainingEvents()
        }
    }

}
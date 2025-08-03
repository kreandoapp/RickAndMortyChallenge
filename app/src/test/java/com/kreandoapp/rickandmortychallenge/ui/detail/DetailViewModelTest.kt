package com.kreandoapp.rickandmortychallenge.ui.detail

import androidx.lifecycle.SavedStateHandle
import com.kreandoapp.rickandmortychallenge.data.ResultState
import com.kreandoapp.rickandmortychallenge.data.source.remote.dto.Location
import com.kreandoapp.rickandmortychallenge.data.source.remote.dto.Origin
import com.kreandoapp.rickandmortychallenge.domain.model.CharacterModel
import com.kreandoapp.rickandmortychallenge.domain.use_case.GetCharacterUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import kotlin.test.Test

class DetailViewModelTest {
    private val dispatcher = StandardTestDispatcher()

    private lateinit var getCharacterUseCase: GetCharacterUseCase
    private lateinit var savedStateHandle: SavedStateHandle
    private lateinit var viewModel: DetailViewModel

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
        getCharacterUseCase = mockk()
        savedStateHandle = SavedStateHandle(mapOf("id" to 1))
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `viewModel loads character and sets state on success`() = runTest {
        // given
        val character = CharacterModel(
            id = 1,
            name = "Rick",
            species = "Human",
            status = "Alive",
            gender = "Male",
            origin = Origin("Earth", "originUrl"),
            location = Location("Earth", "locationUrl"),
            image = "imageUrl"
        )

        coEvery { getCharacterUseCase(1) } returns ResultState.Success(character)

        // when
        viewModel = DetailViewModel(getCharacterUseCase, savedStateHandle)
        advanceUntilIdle()

        // then
        assertEquals(false, viewModel.state.isLoading)
        assertEquals(character, viewModel.state.character)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `viewModel sets error state when use case returns error`() = runTest {
        // given
        coEvery { getCharacterUseCase(1) } returns ResultState.Error("Error")

        // when
        viewModel = DetailViewModel(getCharacterUseCase, savedStateHandle)
        advanceUntilIdle()

        // then
        assertEquals(false, viewModel.state.isLoading)
        assertNull(viewModel.state.character)
    }
}
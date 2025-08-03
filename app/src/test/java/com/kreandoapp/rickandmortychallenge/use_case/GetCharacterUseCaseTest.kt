package com.kreandoapp.rickandmortychallenge.use_case


import com.kreandoapp.rickandmortychallenge.data.ResultState
import com.kreandoapp.rickandmortychallenge.data.source.remote.dto.Location
import com.kreandoapp.rickandmortychallenge.data.source.remote.dto.Origin
import com.kreandoapp.rickandmortychallenge.domain.model.CharacterModel
import com.kreandoapp.rickandmortychallenge.domain.repositories.CharacterRepository
import com.kreandoapp.rickandmortychallenge.domain.use_case.GetCharacterUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.test.assertNull

class GetCharacterUseCaseTest {

    private val repository: CharacterRepository = mockk()
    private val useCase = GetCharacterUseCase(repository)

    @Test
    fun `invoke should return Success when repository returns character`() = runBlocking {
        // given
        val id = 1
        val character = CharacterModel(id, "Rick", "Human", "Earth", "", mockk(), mockk(), "image")
        val expected = ResultState.Success(character)

        coEvery { repository.getCharacter(id) } returns expected

        // when
        val result = useCase(id)

        // then
        assertTrue(result is ResultState.Success)
        assertEquals(character, result.data)
    }

    @Test
    fun `invoke should return Error when repository returns error`() = runBlocking {
        // given
        val id = 99
        val errorMessage = "Character not found"
        val expected = ResultState.Error<CharacterModel>(errorMessage)

        coEvery { repository.getCharacter(id) } returns expected

        // when
        val result = useCase(id)

        // then
        assertTrue(result is ResultState.Error)
        assertEquals(errorMessage, result.message)
        assertNull(result.data)
    }

    @Test
    fun `invoke should return Error with null message if not provided`() = runBlocking {
        // Given
        val id = 999
        val expected = ResultState.Error<CharacterModel>(message = "")

        coEvery { repository.getCharacter(id) } returns expected

        // When
        val result = useCase(id)

        // Then
        assertTrue(result is ResultState.Error)
        assertEquals("", result.message)
    }

    @Test
    fun `invoke should call repository with correct id`() = runBlocking {
        // Given
        val id = 123
        val expected = ResultState.Success(mockk<CharacterModel>())
        coEvery { repository.getCharacter(id) } returns expected

        // When
        useCase(id)

        // Then
        coVerify(exactly = 1) { repository.getCharacter(id) }
    }
}

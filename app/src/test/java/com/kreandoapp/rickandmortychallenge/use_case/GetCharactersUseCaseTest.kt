package com.kreandoapp.rickandmortychallenge.use_case



import com.kreandoapp.rickandmortychallenge.data.ResultState
import com.kreandoapp.rickandmortychallenge.domain.model.Characters
import com.kreandoapp.rickandmortychallenge.domain.repositories.CharacterRepository
import com.kreandoapp.rickandmortychallenge.domain.use_case.GetCharactersUseCase
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import org.junit.Test


class GetCharactersUseCaseTest {

    @Test
    fun `invoke should return characters from repository`() = runBlocking {
        // given
        val page = 1
        val characters = listOf(Characters(1, "Rick", "Human","foto",""))
        val expectedResult = ResultState.Success(characters)

        val repository: CharacterRepository = mockk {
            coEvery { getCharacters(page,null) } returns flowOf(expectedResult)
        }

        val useCase = GetCharactersUseCase(repository)

        // when
        val result = useCase(page).first()

        // then
        assert(expectedResult == result)

    }

    @Test
    fun `invoke should return error when repository fails`() = runBlocking {
        // given
        val page = 1
        val errorMessage = "Server error"
        val expectedResult: ResultState<List<Characters>> = ResultState.Error(errorMessage)

        val repository: CharacterRepository = mockk {
            coEvery { getCharacters(page, null) } returns flowOf(expectedResult)
        }

        val useCase = GetCharactersUseCase(repository)

        // when
        val result = useCase(page).first()

        // then
        assert(expectedResult == result)
    }

    @Test
    fun `invoke should emit Loading then Success`() = runBlocking {
        // given
        val page = 1
        val characters = listOf(Characters(1, "Rick", "Human", "foto", ""))
        val flow = flow {
            emit(ResultState.Loading<List<Characters>>()) // Tipo explícito
            emit(ResultState.Success<List<Characters>>(characters))
        }

        val repository: CharacterRepository = mockk {
            coEvery { getCharacters(page, null) } returns flow
        }

        val useCase = GetCharactersUseCase(repository)

        // when
        val emissions = useCase(page).toList()

        // then
        assert(emissions[0] is ResultState.Loading)
        assert(emissions[1] is ResultState.Success)
        assertEquals(characters, (emissions[1] as ResultState.Success).data)
    }

    @Test
    fun `invoke should emit Loading then Error`() = runBlocking {
        // given
        val page = 1
        val errorMessage = "Network failure"
        val flow = flow {
            emit(ResultState.Loading<List<Characters>>())
            emit(ResultState.Error<List<Characters>>(message = errorMessage))
        }

        val repository: CharacterRepository = mockk {
            coEvery { getCharacters(page, null) } returns flow
        }

        val useCase = GetCharactersUseCase(repository)

        // when
        val emissions = useCase(page).toList()

        // then
        assert(emissions[0] is ResultState.Loading)
        assert(emissions[1] is ResultState.Error)

        val error = emissions[1] as ResultState.Error
        assertEquals(errorMessage, error.message)
        assertEquals(null, error.data)
    }

}

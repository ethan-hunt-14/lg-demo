package com.example.demoassignment

import com.example.demoassignment.domain.model.User
import com.example.demoassignment.domain.repository.UserRepository
import com.example.demoassignment.domain.usecase.GetUsersUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import javax.inject.Inject

class GetUsersUseCaseMockkTest {

    private val repository = mockk<UserRepository>()

    private lateinit var getUsersUseCase: GetUsersUseCase

    @Before
    fun setup() {
        getUsersUseCase = GetUsersUseCase(repository)
    }

    @Test
    fun invoke_returnsUsers() = runTest {

        coEvery {
            repository.getUsers()
        } returns listOf(
            User(
                1,
                "Leanne",
                "Bret",
                "test@test.com"
            )
        )

        val result = getUsersUseCase()

        assertEquals(1, result.size)

        coVerify {
            repository.getUsers()
        }
    }
}
package com.example.demoassignment.domain.usecase

import com.example.demoassignment.domain.model.User
import com.example.demoassignment.domain.repository.UserRepository

class GetUsersUseCase(
    private val repository: UserRepository
) {
    suspend operator fun invoke(): List<User> {
        return repository.getUsers()
    }
}
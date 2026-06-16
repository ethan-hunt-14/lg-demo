package com.example.demoassignment.data

import com.example.demoassignment.domain.model.User
import com.example.demoassignment.domain.repository.UserRepository

class UserRepositoryImpl(
    private val api: ApiService
) : UserRepository {

    override suspend fun getUsers(): List<User> {
        return api.getUsers()
            .map { it.toDomain() }
    }
}
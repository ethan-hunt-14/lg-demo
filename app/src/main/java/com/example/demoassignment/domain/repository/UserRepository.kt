package com.example.demoassignment.domain.repository

import com.example.demoassignment.domain.model.User

interface UserRepository {
    suspend fun getUsers(): List<User>
}
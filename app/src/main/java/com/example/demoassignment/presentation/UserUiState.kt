package com.example.demoassignment.presentation

import com.example.demoassignment.domain.model.User

data class UserUiState(
    val loading: Boolean = false,
    val users: List<User> = emptyList(),
    val error: String? = null
)
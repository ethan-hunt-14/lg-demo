package com.example.demoassignment.data

import com.example.demoassignment.domain.model.User

data class UserDto(
    val id: Int,
    val name: String,
    val username: String,
    val email: String
)

fun UserDto.toDomain() = User(
    id = id,
    name = name,
    username = username,
    email = email
)
package com.example.demoassignment.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.demoassignment.domain.usecase.GetUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class UserViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(UserUiState())
    val state = _state.asStateFlow()

    init {
        loadUsers()
    }

    private fun loadData() = viewModelScope.launch {
        getUsersUseCase.invoke()
    }

    private fun loadUsers() {
        viewModelScope.launch {
            _state.update {
                it.copy(loading = true)
            }

            runCatching {
                getUsersUseCase()
            }.onSuccess { users ->
                _state.update {
                    it.copy(
                        loading = false,
                        users = users
                    )
                }
            }.onFailure { throwable ->
                _state.update {
                    it.copy(
                        loading = false,
                        error = throwable.message
                    )
                }
            }
        }
    }
}
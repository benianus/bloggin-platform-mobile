package com.examdple.bloggin_platform.articles.presnetation.viewModel.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.examdple.bloggin_platform.articles.domain.AuthService
import com.examdple.bloggin_platform.articles.domain.model.User
import com.examdple.bloggin_platform.articles.presnetation.state.auth.RegisterScreenState
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val authService: AuthService,
    private val dispatcher: CoroutineDispatcher
) : ViewModel() {
    private val _uiState = MutableStateFlow(RegisterScreenState())
    val uiState = _uiState.asStateFlow()

    val coroutineErrorHandler =
        CoroutineExceptionHandler { _, throwable ->
            throwable.printStackTrace()
            _uiState.update {
                it.copy(
                    error = throwable.message,
                    isLoading = false
                )
            }
        }

    fun onUsernameChange(username: String) {
        _uiState.update {
            it.copy(
                username = username,
                usernameError = when {
                    username.isBlank() -> "Username cannot be blank"
                    username.length < 3 -> "Username must be at least 3 characters"
                    else -> null
                }
            )
        }
    }

    fun onPasswordChange(password: String) {
        _uiState.update {
            it.copy(
                password = password,
                passwordError = when {
                    password.isBlank() -> "password should not be blank"
                    password.length < 8 -> "password should be at least 8 characters"
                    else -> null
                }
            )
        }
    }

    fun onConfirmPasswordChange(password: String) {
        _uiState.update {
            it.copy(
                passwordConfirmation = password,
                passwordConfirmationError = when {
                    password.isBlank() -> "password should not be blank"
                    password != _uiState.value.password -> "Passwords do not match"
                    password.length < 8 -> "password should be at least 8 characters"
                    else -> null
                }
            )
        }
    }

    fun register() {
        _uiState.update {
            it.copy(
                isLoading = true
            )
        }

        viewModelScope.launch(dispatcher + coroutineErrorHandler) {
            authService.register(
                User(
                    username = _uiState.value.username,
                    password = _uiState.value.password,
                )
            )?.let {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = null
                    )
                }
                return@launch
            }

            _uiState.update {
                it.copy(
                    error = "Something went wrong",
                    isLoading = false
                )
            }
        }
    }
}
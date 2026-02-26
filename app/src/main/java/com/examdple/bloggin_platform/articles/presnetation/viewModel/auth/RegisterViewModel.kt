package com.examdple.bloggin_platform.articles.presnetation.viewModel.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.examdple.bloggin_platform.articles.domain.AuthService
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
        when {
            username.isBlank() -> {
                updateUsernameState(username, "Username cannot be blank")
            }

            username.length < 3 -> {
                updateUsernameState(username, "Username must be at least 3 characters")
            }

            else -> {
                updateUsernameState(username, null)
            }
        }
    }

    fun onPasswordChange(password: String) {
        when {
            password.isBlank() -> {
                updatePasswordState(password, "password should not be blank")
            }

            password.length < 8 -> {
                updatePasswordState(password, "password should be at least 8 characters")
            }

            else -> {
                updatePasswordState(password, null)
            }
        }
    }

    fun onConfirmPasswordChange(password: String) {
        when {
            password.isBlank() -> {
                updatePasswordConfirmationState(password, "password should not be blank")
            }

            password != _uiState.value.password -> {
                updatePasswordConfirmationState(password, "Passwords do not match")
            }

            password.length < 8 -> {
                updatePasswordState(password, "password should be at least 8 characters")
            }

            else -> {
                updatePasswordConfirmationState(password, null)
            }
        }
    }

    private fun updateUsernameState(username: String, message: String?) {
        _uiState.update {
            it.copy(
                username = username,
                usernameError = message
            )
        }
    }

    private fun updatePasswordState(password: String, message: String?) {
        _uiState.update {
            it.copy(
                password = password,
                passwordError = message
            )
        }
    }

    private fun updatePasswordConfirmationState(password: String, message: String?) {
        _uiState.update {
            it.copy(
                passwordConfirmation = password,
                passwordConfirmationError = message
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

        }
    }
}
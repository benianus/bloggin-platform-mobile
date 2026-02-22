package com.examdple.bloggin_platform.articles.presnetation.viewModel.auth

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.examdple.bloggin_platform.articles.domain.AuthService
import com.examdple.bloggin_platform.articles.domain.model.User
import com.examdple.bloggin_platform.articles.presnetation.state.auth.LoginScreenState
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val authService: AuthService,
    private val dispatcher: CoroutineDispatcher
) : ViewModel() {
    private val _uiState = MutableStateFlow(LoginScreenState())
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
                username = username
            )
        }
    }

    fun onPasswordChange(password: String) {
        _uiState.update {
            it.copy(
                password = password
            )
        }
    }

    fun login() {
        _uiState.update {
            it.copy(
                isLoading = true
            )
        }

        viewModelScope.launch(dispatcher + coroutineErrorHandler) {
            authService.login(
                User(
                    username = _uiState.value.username ?: "",
                    password = _uiState.value.password ?: "",
                )
            )?.let {
                Log.i("LOGIN", "Login successful")
                _uiState.update {
                    it.copy(
                        isAuthenticated = true,
                        isLoading = false
                    )
                }
                return@launch
            }

            // in case of error
            Log.i("LOGIN", "login failed")
            _uiState.update {
                it.copy(
                    error = "login failed",
                    isLoading = false
                )
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authService.logout()
            _uiState.update {
                it.copy(
                    username = "",
                    password = "",
                    isAuthenticated = false,
                    isLoading = false
                )
            }
        }
    }
}
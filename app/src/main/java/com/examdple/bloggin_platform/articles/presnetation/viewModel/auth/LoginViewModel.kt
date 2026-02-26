package com.examdple.bloggin_platform.articles.presnetation.viewModel.auth

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.examdple.bloggin_platform.articles.data.datasource.dataStore.TokensDataStore
import com.examdple.bloggin_platform.articles.domain.AuthService
import com.examdple.bloggin_platform.articles.domain.model.User
import com.examdple.bloggin_platform.articles.presnetation.state.auth.LoginScreenState
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed class AuthState {
    object Authenticated : AuthState()
    object UnAuthenticated : AuthState()
}

class LoginViewModel(
    private val authService: AuthService,
    tokensDataStore: TokensDataStore,
    private val dispatcher: CoroutineDispatcher
) : ViewModel() {
    private val _uiState = MutableStateFlow(LoginScreenState())
    val uiState = _uiState.asStateFlow()
    val authState =
        tokensDataStore.accessToken.map {
            if (it.isEmpty() || it.isBlank()) {
                AuthState.UnAuthenticated
            } else {
                AuthState.Authenticated
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = AuthState.UnAuthenticated
        )

    val isFormValid: Boolean =
        uiState.value.usernameError.isNullOrEmpty() && uiState.value.passwordError.isNullOrEmpty()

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

            else -> {
                updatePasswordState(password, null)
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

    fun login() {
        _uiState.update {
            it.copy(
                isLoading = true
            )
        }

        viewModelScope.launch(dispatcher + coroutineErrorHandler) {
            authService.login(
                User(
                    username = _uiState.value.username,
                    password = _uiState.value.password,
                )
            )?.let {
                Log.i("LOGIN", "Login successful")
                _uiState.update { state ->
                    state.copy(
                        isLoading = false
                    )
                }
                return@launch
            }

            // in case of error
            Log.i("LOGIN", "login failed")
            _uiState.update {
                it.copy(
                    error = "invalid credentials",
                    isLoading = false,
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
                    isLoading = false
                )
            }
        }
    }

}
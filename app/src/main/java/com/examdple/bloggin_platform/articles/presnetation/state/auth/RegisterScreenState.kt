package com.examdple.bloggin_platform.articles.presnetation.state.auth

data class RegisterScreenState(
    val username: String = "",
    val password: String = "",
    val passwordConfirmation: String = "",
    val usernameError: String? = " ",
    val passwordError: String? = " ",
    val passwordConfirmationError: String? = " ",
    val isLoading: Boolean = false,
    val error: String? = null
)
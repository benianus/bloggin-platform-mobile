package com.examdple.bloggin_platform.articles.presnetation.state.auth

data class LoginScreenState(
    val username: String = "",
    val password: String = "",
    val usernameError: String? = " ",
    val passwordError: String? = " ",
    val isLoading: Boolean = false,
    val error: String? = null,
    val showDialog: Boolean = false
)
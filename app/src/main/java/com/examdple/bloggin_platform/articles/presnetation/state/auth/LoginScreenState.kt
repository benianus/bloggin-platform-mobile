package com.examdple.bloggin_platform.articles.presnetation.state.auth

data class LoginScreenState(
    val username: String? = null,
    val password: String? = null,
    val isAuthenticated: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)
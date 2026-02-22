package com.examdple.bloggin_platform.articles.presnetation.state.auth

data class RegisterScreenState(
    val username: String? = null,
    val password: String? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
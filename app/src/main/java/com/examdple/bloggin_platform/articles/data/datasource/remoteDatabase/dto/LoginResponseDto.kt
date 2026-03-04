package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto

data class LoginResponseDto(
    val userId: String,
    val accessToken: String,
    val refreshToken: String
)

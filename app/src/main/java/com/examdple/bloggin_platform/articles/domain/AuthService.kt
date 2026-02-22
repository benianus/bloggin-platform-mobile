package com.examdple.bloggin_platform.articles.domain

import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginResponseDto
import com.examdple.bloggin_platform.articles.domain.model.User

interface AuthService {
    suspend fun login(user: User): LoginResponseDto?
    suspend fun logout()
}
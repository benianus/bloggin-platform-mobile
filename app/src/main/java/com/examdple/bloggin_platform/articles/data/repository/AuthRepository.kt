package com.examdple.bloggin_platform.articles.data.repository

import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginResponseDto
import com.examdple.bloggin_platform.articles.domain.model.User

interface AuthRepository {
    suspend fun login(user: User): LoginResponseDto?
    suspend fun logout()
}
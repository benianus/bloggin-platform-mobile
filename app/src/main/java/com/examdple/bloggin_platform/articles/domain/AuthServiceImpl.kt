package com.examdple.bloggin_platform.articles.domain

import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginResponseDto
import com.examdple.bloggin_platform.articles.data.repository.AuthRepository
import com.examdple.bloggin_platform.articles.domain.model.User

class AuthServiceImpl(
    private val authRepository: AuthRepository,
) : AuthService {
    override suspend fun login(user: User): LoginResponseDto? {
        return authRepository.login(user)
    }

    override suspend fun logout() {
        authRepository.logout()
    }
}
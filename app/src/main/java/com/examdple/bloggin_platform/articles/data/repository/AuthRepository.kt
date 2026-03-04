package com.examdple.bloggin_platform.articles.data.repository

import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginResponseDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.RefreshTokenRequestDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.RefreshTokenResponseDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.RegisterResponseDto
import com.examdple.bloggin_platform.articles.domain.model.User

interface AuthRepository {
    suspend fun login(user: User): LoginResponseDto?
    suspend fun logout()
    suspend fun register(user: User): RegisterResponseDto?
    suspend fun refresh(refreshTokenRequestDto: RefreshTokenRequestDto): RefreshTokenResponseDto?
}
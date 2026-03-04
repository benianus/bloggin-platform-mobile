package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase

import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginRequestDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginResponseDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.RefreshTokenRequestDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.RefreshTokenResponseDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.RegisterRequestDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.RegisterResponseDto

interface AuthApiService {
    suspend fun login(loginRequestDto: LoginRequestDto): LoginResponseDto?
    suspend fun register(registerRequestDto: RegisterRequestDto): RegisterResponseDto?
    suspend fun refresh(refreshTokenRequest: RefreshTokenRequestDto): RefreshTokenResponseDto?
}
package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase

import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginRequestDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginResponseDto

interface AuthApiService {
    suspend fun login(loginRequestDto: LoginRequestDto): LoginResponseDto?
}
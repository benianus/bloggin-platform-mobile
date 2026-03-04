package com.examdple.bloggin_platform.articles.data.repository

import android.util.Log
import com.examdple.bloggin_platform.articles.data.datasource.dataStore.TokensDataStore
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.AuthApiService
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginResponseDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.RefreshTokenRequestDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.RefreshTokenResponseDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.RegisterResponseDto
import com.examdple.bloggin_platform.articles.domain.model.User
import com.examdple.bloggin_platform.core.mapper.toLoginRequestDto
import com.examdple.bloggin_platform.core.mapper.toRegisterRequestDto

class AuthRepositoryImpl(
    private val authApiService: AuthApiService,
    private val tokensDataStore: TokensDataStore
) : AuthRepository {
    override suspend fun login(user: User): LoginResponseDto? =
        authApiService.login(user.toLoginRequestDto())?.let { tokens ->
            tokensDataStore.saveTokens(
                accessToken = tokens.accessToken,
                refreshToke = tokens.refreshToken,
            )
            tokens
        }

    override suspend fun logout() = tokensDataStore.removeTokens()
    override suspend fun register(user: User): RegisterResponseDto? {
        return authApiService.register(user.toRegisterRequestDto())
    }

    override suspend fun refresh(
        refreshTokenRequestDto: RefreshTokenRequestDto
    ): RefreshTokenResponseDto? =
        authApiService.refresh(refreshTokenRequestDto)?.let {
            tokensDataStore.saveTokens(
                accessToken = it.accessToken,
                refreshToke = it.refreshToken
            )
            it
        }

}



package com.examdple.bloggin_platform.articles.data.repository

import com.examdple.bloggin_platform.articles.data.datasource.dataStore.TokensDataStoreImpl
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.AuthApiService
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginResponseDto
import com.examdple.bloggin_platform.articles.domain.model.User
import com.examdple.bloggin_platform.core.mapper.toLoginRequestDto

class AuthRepositoryImpl(
    private val authApiService: AuthApiService,
    private val tokensDataStore: TokensDataStoreImpl
) : AuthRepository {
    override suspend fun login(user: User): LoginResponseDto? =
        authApiService.login(user.toLoginRequestDto())?.let { tokens ->
            tokensDataStore.saveTokens(
                accessToken = tokens.accessToken,
                refreshToke = tokens.refreshToken
            )
            tokens
        }

    override suspend fun logout() = tokensDataStore.removeTokens()
}



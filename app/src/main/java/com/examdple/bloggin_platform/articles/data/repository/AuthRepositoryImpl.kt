package com.examdple.bloggin_platform.articles.data.repository

import android.util.Log
import com.examdple.bloggin_platform.articles.data.datasource.dataStore.TokensDataStore
import com.examdple.bloggin_platform.articles.data.datasource.dataStore.TokensDataStoreImpl
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.AuthApiService
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginResponseDto
import com.examdple.bloggin_platform.articles.domain.model.User
import com.examdple.bloggin_platform.core.mapper.toLoginRequestDto
import kotlinx.coroutines.flow.firstOrNull

class AuthRepositoryImpl(
    private val authApiService: AuthApiService,
    private val tokensDataStore: TokensDataStore
) : AuthRepository {
    override suspend fun login(user: User): LoginResponseDto? =
        authApiService.login(user.toLoginRequestDto())?.let { tokens ->
            tokensDataStore.saveTokens(
                accessToken = tokens.accessToken,
                refreshToke = tokens.refreshToken
            )
            Log.i("TOKENS", "Tokens saved ${tokensDataStore.refreshToken.firstOrNull()}")
            Log.i("TOKENS", "Tokens saved ${tokensDataStore.accessToken.firstOrNull()}")
            tokens
        }

    override suspend fun logout() = tokensDataStore.removeTokens()
}



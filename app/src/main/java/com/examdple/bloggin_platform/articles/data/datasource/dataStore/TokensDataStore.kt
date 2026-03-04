package com.examdple.bloggin_platform.articles.data.datasource.dataStore

import kotlinx.coroutines.flow.Flow

interface TokensDataStore {
    val accessToken: Flow<String>
    val refreshToken: Flow<String>
    val userId: Flow<String>
    suspend fun saveTokens(accessToken: String, refreshToke: String)
    suspend fun removeTokens()
}
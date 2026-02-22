package com.examdple.bloggin_platform.articles.data.datasource.dataStore

interface TokensDataStore {
    suspend fun getAccessToken(): String
    suspend fun getRefreshToken(): String
    suspend fun saveTokens(accessToken: String, refreshToke: String)
    suspend fun removeTokens()
}
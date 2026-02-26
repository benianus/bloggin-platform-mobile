package com.examdple.bloggin_platform.core.config

import android.util.Log
import com.examdple.bloggin_platform.articles.data.datasource.dataStore.TokensDataStore
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.jackson.jackson
import kotlinx.coroutines.flow.first

fun createHttpClient(tokenDataStore: TokensDataStore) =
    HttpClient(CIO) {
        install(ContentNegotiation) {
            jackson()
        }

        install(Logging) {
            logger = Logger.DEFAULT
            level = LogLevel.HEADERS
        }

        install(Auth) {
            bearer {
                loadTokens {
                    Log.i("access_token", tokenDataStore.accessToken.first())
                    Log.i("refresh_token", tokenDataStore.refreshToken.first())
                    BearerTokens(
                        accessToken = tokenDataStore.accessToken.first(),
                        refreshToken = tokenDataStore.refreshToken.first()
                    )
                }
            }
        }
    }
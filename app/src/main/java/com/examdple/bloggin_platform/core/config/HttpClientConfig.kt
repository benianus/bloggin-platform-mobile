package com.examdple.bloggin_platform.core.config

import com.examdple.bloggin_platform.articles.data.datasource.dataStore.TokensDataStoreImpl
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.jackson.jackson

fun createHttpClient(dataStore: TokensDataStoreImpl) =
    HttpClient(CIO) {
        install(ContentNegotiation) {
            jackson()
        }

        install(Logging) {
            logger = Logger.DEFAULT
            level = LogLevel.HEADERS
        }

//        install(Auth) {
//            bearer {
//                loadTokens {
//                    Log.i("access_token", dataStore.getAccessToken())
//                    Log.i("refresh_token", dataStore.getRefreshToken())
//                    BearerTokens(
//                        accessToken = dataStore.getAccessToken(),
//                        refreshToken = dataStore.getRefreshToken()
//                    )
//                }
//            }
//        }
    }
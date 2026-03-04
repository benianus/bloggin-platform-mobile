package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase

import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.GlobalResponse
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginRequestDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginResponseDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.RefreshTokenRequestDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.RefreshTokenResponseDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.RegisterRequestDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.RegisterResponseDto
import com.examdple.bloggin_platform.core.util.BASE_URL
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class AuthApiServiceImpl(
    private val client: HttpClient,
) : AuthApiService {
    override suspend fun login(loginRequestDto: LoginRequestDto): LoginResponseDto? {
        return try {
            client.post("${BASE_URL}/auth/login") {
                contentType(ContentType.Application.Json)
                setBody(loginRequestDto)
            }.body<GlobalResponse<LoginResponseDto>>().data
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun register(registerRequestDto: RegisterRequestDto): RegisterResponseDto? {
        return try {
            client.post("${BASE_URL}/auth/register") {
                contentType(ContentType.Application.Json)
                setBody(registerRequestDto)
            }.body<GlobalResponse<RegisterResponseDto>>().data
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun refresh(refreshTokenRequest: RefreshTokenRequestDto): RefreshTokenResponseDto? {
        return try {
            client.post("") {
                contentType(ContentType.Application.Json)
                setBody(refreshTokenRequest)
            }.body<GlobalResponse<RefreshTokenResponseDto>>().data
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
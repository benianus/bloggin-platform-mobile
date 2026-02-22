package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase

import android.util.Log
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.GlobalResponse
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginRequestDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginResponseDto
import com.examdple.bloggin_platform.core.util.BASE_URL
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType

class AuthApiServiceImpl(
    private val client: HttpClient,
) : AuthApiService {
    override suspend fun login(loginRequestDto: LoginRequestDto): LoginResponseDto? {
        return try {
            val response = client.post("${BASE_URL}/auth/login") {
                contentType(ContentType.Application.Json)
                setBody(loginRequestDto)
            }
            Log.i("LOGIN_RESPONSE", response.bodyAsText())
            response.body<GlobalResponse<LoginResponseDto>>().data
        } catch (e: Exception) {
            Log.i("LOGIN_ERROR", e.message ?: "")
            e.printStackTrace()
            null
        }
    }
}
package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase

import android.util.Log
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.GlobalResponse
import com.examdple.bloggin_platform.core.util.BASE_URL
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpHeaders


class ArticleApiServiceImpl(
    private val httpClient: HttpClient
) : ArticleApiService {
    override suspend fun findAll(): List<ArticleDto>? {
        val response: HttpResponse = httpClient.get("${BASE_URL}/articles")
        return response.body<GlobalResponse<ArticleDto>>().data
    }

    override suspend fun findById(id: String): ArticleDto? {
        return null
    }

    override suspend fun save(article: ArticleDto): ArticleDto? {
        return null
    }

    override suspend fun update(
        article: ArticleDto,
        id: Long
    ): ArticleDto? {
        return null
    }

    override suspend fun delete(id: Long) {
        TODO("Not yet implemented")
    }

}
package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase

import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleCreateDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleIsFavoriteUpdateDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleUpdateDto
import com.examdple.bloggin_platform.core.util.BASE_URL
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody

class ArticleApiServiceImpl(
    private val httpClient: HttpClient
) : ArticleApiService {
    override suspend fun findAll(): List<ArticleDto>? {
        return try {
            val response = httpClient.get("${BASE_URL}/articles")
            response.body()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun findById(id: String): ArticleDto? {
        return try {
            val response = httpClient.get("${BASE_URL}/articles/${id}")
            response.body()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun save(article: ArticleCreateDto) {
        try {
            val response = httpClient.post("${BASE_URL}/articles") {
                setBody(article)
            }
            response.body()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun update(article: ArticleUpdateDto, id: String) {
        try {
            val response = httpClient.put("${BASE_URL}/articles/${id}") {
                setBody(article)
            }
            response.body()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun delete(id: String) {
        try {
            val response = httpClient.delete("${BASE_URL}/articles/${id}")
            response.body()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun toggleArticleAsFavorite(
        article: ArticleIsFavoriteUpdateDto,
        id: String
    ) {
        try {
            val response =
                httpClient.put("${BASE_URL}/articles/${id}/is-favorite") {
                    setBody(article)
                }
            response.body()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
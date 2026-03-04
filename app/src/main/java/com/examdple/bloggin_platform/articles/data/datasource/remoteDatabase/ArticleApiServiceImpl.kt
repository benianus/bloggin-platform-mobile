package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase

import android.util.Log
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleCreateDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleIsFavoriteUpdateDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleUpdateDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.GlobalResponse
import com.examdple.bloggin_platform.core.util.BASE_URL
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class ArticleApiServiceImpl(
    private val client: HttpClient
) : ArticleApiService {
    override suspend fun findAll(): List<ArticleDto>? {
        return try {
            val response = client.get("${BASE_URL}/articles") {
                contentType(ContentType.Application.Json)
            }
            response.body<GlobalResponse<List<ArticleDto>>>().data
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun findById(id: String): ArticleDto? {
        return try {
            val response = client.get("${BASE_URL}/articles/${id}")
            response.body()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun save(article: ArticleCreateDto) {
        try {
            val response = client.post("${BASE_URL}/articles") {
                contentType(ContentType.Application.Json)
                setBody(article)
            }
            response.body()
        } catch (e: Exception) {
            Log.i("article_api_service", "save: ${e.message}")
            e.printStackTrace()
        }
    }

    override suspend fun update(article: ArticleUpdateDto, id: String) {
        try {
            val response = client.put("${BASE_URL}/articles/${id}") {
                contentType(ContentType.Application.Json)
                setBody(article)
            }
            response.body()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun delete(id: String) {
        try {
            val response = client.delete("${BASE_URL}/articles/${id}") {
                contentType(ContentType.Application.Json)
            }
            response.body()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun toggleArticleAsFavorite(
        article: ArticleIsFavoriteUpdateDto,
        id: String
    ) {
        Log.i("Article", article.toString())
        Log.i("Article_Id", id)
        try {
            val response =
                client.put("${BASE_URL}/articles/7e87fcc0-ca96-4fad-a0f3-f0fe26c8ef41/is-favorite") {
                    contentType(ContentType.Application.Json)
                    setBody(article)
                }
            response.body()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase

import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleDto

interface ArticleApiService {
    suspend fun findAll(): List<ArticleDto>?
    suspend fun findById(id: String): ArticleDto?
    suspend fun save(article: ArticleDto): ArticleDto?
    suspend fun update(article: ArticleDto, id: Long): ArticleDto?
    suspend fun delete(id: Long)
}
package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase

import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleCreateDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleIsFavoriteUpdateDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleUpdateDto
import com.examdple.bloggin_platform.articles.domain.model.Article

interface ArticleApiService {
    suspend fun findAll(): List<ArticleDto>?
    suspend fun findById(id: String): ArticleDto?
    suspend fun save(article: ArticleCreateDto)
    suspend fun update(article: ArticleUpdateDto, id: String)
    suspend fun delete(id: String)
    suspend fun toggleArticleAsFavorite(
        article: ArticleIsFavoriteUpdateDto,
        id: String
    )

}
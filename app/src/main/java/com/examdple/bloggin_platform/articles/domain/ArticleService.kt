package com.examdple.bloggin_platform.articles.domain

import com.examdple.bloggin_platform.articles.domain.model.Article
import kotlinx.coroutines.flow.Flow

interface ArticleService {
    suspend fun findAll(): Flow<List<Article>>
    suspend fun findById(id: String): Flow<Article>
    suspend fun save(article: Article)
    suspend fun update(article: Article)
    suspend fun delete(article: Article)
    suspend fun findAllFavorites(): Flow<List<Article>>
    suspend fun toggleArticleAsFavorite(article: Article)
}
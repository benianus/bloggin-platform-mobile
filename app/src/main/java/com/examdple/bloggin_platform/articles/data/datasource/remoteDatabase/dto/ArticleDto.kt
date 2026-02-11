package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto

data class GlobalResponse<T>(
    val data: List<T>?,
    val status: String?,
    val errors: List<ErrorItem>?
)

data class ArticleDto(
    val id: String,
    val title: String,
    val content: String,
    val isFavorite: Boolean,
    val publishedAt: String,
    val updatedAt: String,
    val userId: String
)

data class ErrorItem(val message: String?)
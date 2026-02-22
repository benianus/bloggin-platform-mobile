package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto

data class ArticleDto(
    val id: String,
    val title: String,
    val content: String,
    val isFavorite: Boolean,
    val publishedAt: String,
    val updatedAt: String,
    val userId: String
)
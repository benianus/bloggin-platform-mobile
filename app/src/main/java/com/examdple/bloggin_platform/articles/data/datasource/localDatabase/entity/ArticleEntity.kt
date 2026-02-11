package com.examdple.bloggin_platform.articles.data.datasource.localDatabase.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "articles")
data class ArticleEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val content: String,
    @ColumnInfo(name = "is_favorite", defaultValue = "false")
    val isFavorite: Boolean = false,
    @ColumnInfo(name = "published_at", defaultValue = "current_timestamp")
    val publishedAt: String,
    @ColumnInfo(name = "updated_at", defaultValue = "current_timestamp")
    val updatedAt: String,
    @ColumnInfo(name = "user_id")
    val userId: String
)

package com.examdple.bloggin_platform.articles.data.datasource.localDatabase.entity

import androidx.room.Entity

@Entity
data class ArticleEditEntity(
    val id: String,
    val title: String,
    val content: String
)

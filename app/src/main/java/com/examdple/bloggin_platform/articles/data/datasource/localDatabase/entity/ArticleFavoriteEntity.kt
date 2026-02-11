package com.examdple.bloggin_platform.articles.data.datasource.localDatabase.entity

import androidx.room.ColumnInfo
import androidx.room.Entity

@Entity
data class ArticleFavoriteEntity(
    val id: String,

    @ColumnInfo(name = "is_favorite")
    val isFavorite: Boolean
)
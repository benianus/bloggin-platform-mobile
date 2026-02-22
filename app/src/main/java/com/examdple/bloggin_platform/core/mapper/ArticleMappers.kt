package com.examdple.bloggin_platform.core.mapper

import com.examdple.bloggin_platform.articles.data.datasource.localDatabase.entity.ArticleEditEntity
import com.examdple.bloggin_platform.articles.data.datasource.localDatabase.entity.ArticleEntity
import com.examdple.bloggin_platform.articles.data.datasource.localDatabase.entity.ArticleFavoriteEntity
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleCreateDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleIsFavoriteUpdateDto
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.ArticleUpdateDto
import com.examdple.bloggin_platform.articles.domain.model.Article

fun ArticleDto.toModel() =
    Article(
        id = id,
        title = title,
        content = content,
        publishedAt = publishedAt,
        updatedAt = updatedAt,
        userId = userId
    )

fun ArticleEntity.toModel() =
    Article(
        id = id,
        title = title,
        content = content,
        isFavorite = isFavorite,
        publishedAt = publishedAt,
        updatedAt = updatedAt,
        userId = userId
    )

fun List<ArticleEntity>.toModel(): List<Article> =
    this.map {
        it.toModel()
    }

fun Article.toEntity(): ArticleEntity =
    ArticleEntity(
        id = id,
        title = title,
        content = content,
        publishedAt = publishedAt,
        updatedAt = updatedAt,
        userId = userId
    )

fun Article.toEditEntity() =
    ArticleEditEntity(
        id = id,
        title = title,
        content = content
    )

fun Article.toFavoriteEntity() =
    ArticleFavoriteEntity(
        id = id,
        isFavorite = !isFavorite
    )

fun ArticleDto.toEntity() =
    ArticleEntity(
        id = id,
        title = title,
        content = content,
        isFavorite = isFavorite,
        publishedAt = publishedAt,
        updatedAt = updatedAt,
        userId = userId
    )

fun Article.toCreateDto(): ArticleCreateDto {
    return ArticleCreateDto(
        title = this.title,
        content = this.content
    )
}

fun Article.toUpdateDto(): ArticleUpdateDto =
    ArticleUpdateDto(
        title = this.title,
        content = this.content
    )

fun Article.toUpdateFavoriteDto(): ArticleIsFavoriteUpdateDto =
    ArticleIsFavoriteUpdateDto(
        isFavorite = !isFavorite
    )



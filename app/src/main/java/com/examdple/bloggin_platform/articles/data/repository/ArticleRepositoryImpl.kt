package com.examdple.bloggin_platform.articles.data.repository

import android.util.Log
import com.examdple.bloggin_platform.articles.data.datasource.localDatabase.ArticleDao
import com.examdple.bloggin_platform.articles.data.datasource.localDatabase.entity.ArticleEntity
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.ArticleApiService
import com.examdple.bloggin_platform.articles.domain.model.Article
import com.examdple.bloggin_platform.core.util.toEditEntity
import com.examdple.bloggin_platform.core.util.toEntity
import com.examdple.bloggin_platform.core.util.toFavoriteEntity
import com.examdple.bloggin_platform.core.util.toModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import kotlin.time.Clock
import kotlin.uuid.Uuid

class ArticleRepositoryImpl(
    private val articleDao: ArticleDao,
    private val articleApiService: ArticleApiService
) : ArticleRepository {
    val articles = listOf(
        ArticleEntity(
            id = UUID.randomUUID().toString(),
            title = "First title",
            content = "First content",
            publishedAt = Clock.System.now().toString(),
            updatedAt = Clock.System.now().toString(),
            userId = UUID.randomUUID().toString()
        ),
        ArticleEntity(
            id = UUID.randomUUID().toString(),
            title = "First title",
            content = "First content",
            publishedAt = Clock.System.now().toString(),
            updatedAt = Clock.System.now().toString(),
            userId = UUID.randomUUID().toString()
        ),
        ArticleEntity(
            id = UUID.randomUUID().toString(),
            title = "First title",
            content = "First content",
            publishedAt = Clock.System.now().toString(),
            updatedAt = Clock.System.now().toString(),
            userId = UUID.randomUUID().toString()
        )
    )

    override suspend fun findAll(): Flow<List<Article>> {
        val articles = articleApiService.findAll()
        articleDao.saveAll(articles)
        return articleDao.findAll().map { it.toModel() }
    }

    override suspend fun findById(id: String): Flow<Article> =
        articleDao.findById(id).map { it.toModel() }

    override suspend fun save(article: Article) = articleDao.save(article.toEntity())

    override suspend fun update(article: Article) = articleDao.update(article.toEditEntity())

    override suspend fun delete(article: Article) = articleDao.delete(article.toEntity())

    override suspend fun findAllFavorites(): Flow<List<Article>> =
        articleDao.findAllFavorites().map { it.toModel() }

    override suspend fun toggleArticleAsFavorite(article: Article): Unit =
        articleDao.toggleArticleAsFavorite(article.toFavoriteEntity())
}
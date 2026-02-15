package com.examdple.bloggin_platform.articles.data.repository

import com.examdple.bloggin_platform.articles.data.datasource.localDatabase.ArticleDao
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.ArticleApiService
import com.examdple.bloggin_platform.articles.domain.model.Article
import com.examdple.bloggin_platform.core.util.toCreateDto
import com.examdple.bloggin_platform.core.util.toEditEntity
import com.examdple.bloggin_platform.core.util.toEntity
import com.examdple.bloggin_platform.core.util.toFavoriteEntity
import com.examdple.bloggin_platform.core.util.toModel
import com.examdple.bloggin_platform.core.util.toUpdateDto
import com.examdple.bloggin_platform.core.util.toUpdateFavoriteDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class ArticleRepositoryImpl(
    private val articleDao: ArticleDao,
    private val articleApiService: ArticleApiService
) : ArticleRepository {
    override suspend fun findAll(): Flow<List<Article>> =
        try {
            val apiResponse = articleApiService.findAll()
            val favArticles = articleDao.findAllFavorites().first()

            apiResponse?.let { articles ->
                articleDao.saveAll(articles.map { it.toEntity() })
            }

            articleDao.updateAllFavorites(favArticles)
            articleDao.findAll().map { it.toModel() }
        } catch (e: Exception) {
            e.printStackTrace()
            articleDao.findAll().map { it.toModel() }
        }

    override suspend fun findById(id: String): Flow<Article> =
        articleDao.findById(id).map { it.toModel() }

    override suspend fun save(article: Article) {
        articleApiService.save(article.toCreateDto())
        articleDao.save(article.toEntity())
    }

    override suspend fun update(article: Article) {
        articleApiService.update(article.toUpdateDto(), article.id)
        articleDao.update(article.toEditEntity())
    }

    override suspend fun delete(article: Article) = articleDao.delete(article.toEntity())

    override suspend fun findAllFavorites(): Flow<List<Article>> =
        articleDao.findAllFavorites().map { it.toModel() }

    override suspend fun toggleArticleAsFavorite(article: Article) {
        articleApiService.toggleArticleAsFavorite(
            article = article.toUpdateFavoriteDto(),
            id = article.id
        )
        articleDao.toggleArticleAsFavorite(article.toFavoriteEntity())
    }
}



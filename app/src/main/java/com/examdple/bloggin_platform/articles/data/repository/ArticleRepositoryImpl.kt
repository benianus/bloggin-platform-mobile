package com.examdple.bloggin_platform.articles.data.repository

import android.util.Log
import com.examdple.bloggin_platform.articles.data.datasource.dataStore.TokensDataStore
import com.examdple.bloggin_platform.articles.data.datasource.localDatabase.ArticleDao
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.ArticleApiService
import com.examdple.bloggin_platform.articles.domain.model.Article
import com.examdple.bloggin_platform.core.mapper.toCreateDto
import com.examdple.bloggin_platform.core.mapper.toEditEntity
import com.examdple.bloggin_platform.core.mapper.toEntity
import com.examdple.bloggin_platform.core.mapper.toFavoriteEntity
import com.examdple.bloggin_platform.core.mapper.toModel
import com.examdple.bloggin_platform.core.mapper.toUpdateDto
import com.examdple.bloggin_platform.core.mapper.toUpdateFavoriteDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map

class ArticleRepositoryImpl(
    private val articleDao: ArticleDao,
    private val articleApiService: ArticleApiService,
) : ArticleRepository {
    override suspend fun findAll(): Flow<List<Article>> {
        return try {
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
    }

    override suspend fun findById(id: String): Flow<Article> =
        articleDao.findById(id).map { it.toModel() }

    override suspend fun save(article: Article) {
        articleDao.save(article.toEntity())
        articleApiService.save(article.toCreateDto())
    }

    override suspend fun update(article: Article) {
        articleDao.update(article.toEditEntity())
        articleApiService.update(article.toUpdateDto(), article.id)
    }

    override suspend fun delete(article: Article) {
        articleDao.delete(article.toEntity())
        articleApiService.delete(article.id)
    }

    override suspend fun findAllFavorites(): Flow<List<Article>> =
        articleDao.findAllFavorites().map { it.toModel() }

    override suspend fun toggleArticleAsFavorite(article: Article) {
        articleDao.toggleArticleAsFavorite(article.toFavoriteEntity())
        articleApiService.toggleArticleAsFavorite(
            article = article.toUpdateFavoriteDto(),
            id = article.id
        )
    }
}



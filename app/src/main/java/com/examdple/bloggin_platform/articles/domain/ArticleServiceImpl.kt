package com.examdple.bloggin_platform.articles.domain

import com.examdple.bloggin_platform.articles.data.repository.ArticleRepository
import com.examdple.bloggin_platform.articles.domain.model.Article
import kotlinx.coroutines.flow.Flow

class ArticleServiceImpl(
    private val articleRepository: ArticleRepository
) : ArticleService {
    override suspend fun findAll(): Flow<List<Article>> =
        articleRepository.findAll()

    override suspend fun findById(id: String): Flow<Article> = articleRepository.findById(id)

    override suspend fun save(article: Article) = articleRepository.save(article)

    override suspend fun update(article: Article): Unit = articleRepository.update(article)

    override suspend fun delete(article: Article) = articleRepository.delete(article)

    override suspend fun findAllFavorites(): Flow<List<Article>> =
        articleRepository.findAllFavorites()

    override suspend fun toggleArticleAsFavorite(article: Article) =
        articleRepository.toggleArticleAsFavorite(article)
}
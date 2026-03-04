package com.examdple.bloggin_platform.articles.presnetation.state.article

import com.examdple.bloggin_platform.articles.domain.model.Article

data class FavoriteArticlesScreenState(
    val articles: List<Article> = emptyList(),
    val article: Article = Article(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val showDialog: Boolean = false
)
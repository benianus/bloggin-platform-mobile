package com.examdple.bloggin_platform.articles.presnetation.state.article

import com.examdple.bloggin_platform.articles.domain.model.Article

data class ArticleDetailsScreenState(
    val article: Article? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

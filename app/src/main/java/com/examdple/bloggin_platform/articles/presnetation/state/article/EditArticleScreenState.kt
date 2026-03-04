package com.examdple.bloggin_platform.articles.presnetation.state.article

data class EditArticleScreenState(
    val id: String = "",
    val title: String = "",
    val content: String = "",
    val titleError: String? = " ",
    val contentError: String? = " ",
    val isLoading: Boolean = false,
    val error: String? = null
)

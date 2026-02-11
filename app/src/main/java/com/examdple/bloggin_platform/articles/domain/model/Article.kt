package com.examdple.bloggin_platform.articles.domain.model

import kotlin.time.Clock

data class Article(
    val id: String = "",
    val title: String,
    val content: String,
    val isFavorite: Boolean = false,
    val publishedAt: String = Clock.System.now().toString(),
    val updatedAt: String = Clock.System.now().toString(),
    val userId: String = ""
) {
    constructor() : this(title = "", content = "")
}
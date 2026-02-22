package com.examdple.bloggin_platform.articles.domain.model

import kotlin.time.Clock

data class User(
    val id: String = "",
    val username: String,
    val password: String,
    val role: String = "USER",
    val createdAt: String = Clock.System.now().toString(),
    val updatedAt: String = Clock.System.now().toString()
) {
    constructor() : this(username = "", password = "")
}

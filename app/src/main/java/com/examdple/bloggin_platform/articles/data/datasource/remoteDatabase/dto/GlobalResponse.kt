package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class GlobalResponse<T>(
    val data: T?,
    val status: String?,
    val errors: List<ErrorItem>?,
)

data class ErrorItem(val message: String?)


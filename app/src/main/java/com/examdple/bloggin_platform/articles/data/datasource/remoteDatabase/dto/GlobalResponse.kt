package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class GlobalResponse<T>(
    val data: T?,
    val errors: List<ErrorItem>?,
    val status: String?
) {
    data class ErrorItem(val message: String?)
}


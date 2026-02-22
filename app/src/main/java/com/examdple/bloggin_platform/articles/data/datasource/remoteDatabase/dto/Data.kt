package com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto


import com.fasterxml.jackson.annotation.JsonProperty

data class Data(
    @JsonProperty("accessToken")
    val accessToken: String?,
    @JsonProperty("refreshToken")
    val refreshToken: String?
)
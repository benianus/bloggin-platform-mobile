package com.examdple.bloggin_platform.core.mapper

import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.dto.LoginRequestDto
import com.examdple.bloggin_platform.articles.domain.model.User

fun User.toLoginRequestDto(): LoginRequestDto =
    LoginRequestDto(
        username = username,
        password = password
    )

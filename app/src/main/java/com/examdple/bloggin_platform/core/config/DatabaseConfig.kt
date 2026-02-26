package com.examdple.bloggin_platform.core.config

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.examdple.bloggin_platform.articles.data.datasource.localDatabase.ArticleDao
import com.examdple.bloggin_platform.articles.data.datasource.localDatabase.ArticleDatabase

fun createDatabase(context: Context) =
    Room
        .databaseBuilder(
            context = context,
            klass = ArticleDatabase::class.java,
            name = "bloggin_platform"
        )
        .fallbackToDestructiveMigration(true)
        .build()
        .articleDao()
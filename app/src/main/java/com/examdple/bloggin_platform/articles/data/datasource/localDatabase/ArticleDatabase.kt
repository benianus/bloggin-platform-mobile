package com.examdple.bloggin_platform.articles.data.datasource.localDatabase

import androidx.room.Database
import androidx.room.RoomDatabase
import com.examdple.bloggin_platform.articles.data.datasource.localDatabase.entity.ArticleEntity

@Database(entities = [ArticleEntity::class], version = 10, exportSchema = false)
abstract class ArticleDatabase : RoomDatabase() {
    abstract fun articleDao(): ArticleDao
}
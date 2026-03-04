package com.examdple.bloggin_platform.articles.data.datasource.localDatabase

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.examdple.bloggin_platform.articles.data.datasource.localDatabase.entity.ArticleEditEntity
import com.examdple.bloggin_platform.articles.data.datasource.localDatabase.entity.ArticleEntity
import com.examdple.bloggin_platform.articles.data.datasource.localDatabase.entity.ArticleFavoriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleDao {
    @Query("select * from articles")
    fun findAll(): Flow<List<ArticleEntity>>

    @Query("select * from articles where id = :id")
    fun findById(id: String): Flow<ArticleEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveAll(articles: List<ArticleEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(article: ArticleEntity)

    @Update(entity = ArticleEntity::class)
    suspend fun update(article: ArticleEditEntity)

    @Update(entity = ArticleEntity::class)
    suspend fun updateAllFavorites(articles: List<ArticleEntity>)

    @Delete
    suspend fun delete(article: ArticleEntity)

    @Query("select * from articles where is_favorite = 1")
    fun findAllFavorites(): Flow<List<ArticleEntity>>

    @Update(entity = ArticleEntity::class)
    suspend fun toggleArticleAsFavorite(articleFavoriteEntity: ArticleFavoriteEntity)

    @Query("delete from articles")
    suspend fun deleteAll()
}
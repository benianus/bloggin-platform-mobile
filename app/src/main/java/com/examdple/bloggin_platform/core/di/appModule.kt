package com.examdple.bloggin_platform.core.di

import android.app.Application
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.ArticleApiServiceImpl
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.ArticleApiService
import com.examdple.bloggin_platform.articles.data.repository.ArticleRepositoryImpl
import com.examdple.bloggin_platform.articles.data.repository.ArticleRepository
import com.examdple.bloggin_platform.articles.domain.ArticleServiceImpl
import com.examdple.bloggin_platform.articles.domain.ArticleService
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.ArticleDetailsViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.ArticlesViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.CreateArticleViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.EditArticleViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.FavoriteArticlesViewModel
import com.examdple.bloggin_platform.core.config.createDatabase
import com.examdple.bloggin_platform.core.config.createHttpClient
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module

fun appModule(app: Application) = module {
    single { createDatabase(app) }
    single { createHttpClient() }
    single<ArticleApiService> { ArticleApiServiceImpl(get()) }
    single<ArticleRepository> { ArticleRepositoryImpl(get(), get()) }
    single<ArticleService> { ArticleServiceImpl(get()) }
    viewModel { ArticlesViewModel(get(), get(named(CoDispatchers.IO))) }
    viewModel { ArticleDetailsViewModel(get(), get(named(CoDispatchers.IO)), get()) }
    viewModel { CreateArticleViewModel(get(), get(named(CoDispatchers.IO))) }
    viewModel { FavoriteArticlesViewModel(get(), get(named(CoDispatchers.IO))) }
    viewModel { EditArticleViewModel(get(), get(named(CoDispatchers.IO)), get()) }
}
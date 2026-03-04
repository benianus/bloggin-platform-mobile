package com.examdple.bloggin_platform.core.di

import android.app.Application
import com.examdple.bloggin_platform.articles.data.datasource.dataStore.TokensDataStore
import com.examdple.bloggin_platform.articles.data.datasource.dataStore.TokensDataStoreImpl
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.ArticleApiService
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.ArticleApiServiceImpl
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.AuthApiService
import com.examdple.bloggin_platform.articles.data.datasource.remoteDatabase.AuthApiServiceImpl
import com.examdple.bloggin_platform.articles.data.repository.ArticleRepository
import com.examdple.bloggin_platform.articles.data.repository.ArticleRepositoryImpl
import com.examdple.bloggin_platform.articles.data.repository.AuthRepository
import com.examdple.bloggin_platform.articles.data.repository.AuthRepositoryImpl
import com.examdple.bloggin_platform.articles.domain.ArticleService
import com.examdple.bloggin_platform.articles.domain.ArticleServiceImpl
import com.examdple.bloggin_platform.articles.domain.AuthService
import com.examdple.bloggin_platform.articles.domain.AuthServiceImpl
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.ArticleDetailsViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.ArticlesViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.CreateArticleViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.EditArticleViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.article.FavoriteArticlesViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.auth.LoginViewModel
import com.examdple.bloggin_platform.articles.presnetation.viewModel.auth.RegisterViewModel
import com.examdple.bloggin_platform.core.config.createDatabase
import com.examdple.bloggin_platform.core.config.createHttpClient
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module


fun appModule() = module {
    single { createDatabase(get()) }
    single { createHttpClient(get()) }

    single<TokensDataStore> { TokensDataStoreImpl(get()) }

    single<ArticleApiService> { ArticleApiServiceImpl(get()) }
    single<ArticleRepository> { ArticleRepositoryImpl(get(), get()) }
    single<ArticleService> { ArticleServiceImpl(get()) }

    single<AuthApiService> { AuthApiServiceImpl(get()) }
    single<AuthRepository> { AuthRepositoryImpl(get(), get()) }
    single<AuthService> { AuthServiceImpl(get()) }

    viewModel { ArticlesViewModel(get(), get(named(CoDispatchers.IO))) }
    viewModel { ArticleDetailsViewModel(get(), get(named(CoDispatchers.IO)), get()) }
    viewModel { CreateArticleViewModel(get(), get(named(CoDispatchers.IO)), get()) }
    viewModel { FavoriteArticlesViewModel(get(), get(named(CoDispatchers.IO))) }
    viewModel { EditArticleViewModel(get(), get(named(CoDispatchers.IO)), get()) }

    viewModel { LoginViewModel(get(), get(), get(named(CoDispatchers.IO))) }
    viewModel { RegisterViewModel(get(), get(named(CoDispatchers.IO))) }
}
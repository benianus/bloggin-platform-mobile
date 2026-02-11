package com.examdple.bloggin_platform.core.di

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import org.koin.core.qualifier.named
import org.koin.dsl.module

fun coroutinesDispatchersModule() = module {
    single<CoroutineDispatcher>(named(CoDispatchers.IO)) { Dispatchers.IO }
    single<CoroutineDispatcher>(named(CoDispatchers.Main)) { Dispatchers.Main }
}

enum class CoDispatchers {
    IO,
    Main
}
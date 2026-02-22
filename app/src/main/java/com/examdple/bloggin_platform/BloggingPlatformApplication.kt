package com.examdple.bloggin_platform

import android.app.Application
import com.examdple.bloggin_platform.core.di.appModule
import com.examdple.bloggin_platform.core.di.coroutinesDispatchersModule
import io.kotzilla.sdk.analytics.koin.analytics
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class BloggingPlatformApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@BloggingPlatformApplication)
            analytics()
            modules(
                appModule(this@BloggingPlatformApplication),
                coroutinesDispatchersModule(),
            )
        }
    }
}
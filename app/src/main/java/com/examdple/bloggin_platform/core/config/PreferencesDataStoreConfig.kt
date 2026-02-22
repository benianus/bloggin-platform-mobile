package com.examdple.bloggin_platform.core.config

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

private const val TOKENS_PREFERENCE_NAME = "tokens_preferences"
private val Context.tokensPreferencesDataStore: DataStore<Preferences> by preferencesDataStore(
    name = TOKENS_PREFERENCE_NAME
)

fun createTokensPreferencesDataStore(app: Application): DataStore<Preferences> =
    app.tokensPreferencesDataStore
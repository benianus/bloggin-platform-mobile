package com.examdple.bloggin_platform.articles.data.datasource.dataStore

import android.content.Context
import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import okio.IOException

class TokensDataStoreImpl(
    context: Context
) : TokensDataStore {
    companion object {
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
        val USER_ID = stringPreferencesKey("user_id")
        const val TAG = "tokens_data_store"
        const val TOKENS_PREFERENCE_NAME = "tokens_preferences"
    }

    private val Context.tokensDataStore: DataStore<Preferences> by preferencesDataStore(
        name = TOKENS_PREFERENCE_NAME
    )
    private val dataStore = context.tokensDataStore
    override val accessToken = dataStore.data
        .catch {
            if (it is IOException) {
                Log.i(TAG, "Error reading preferences")
                emit(emptyPreferences())
            } else {
                it
            }
        }.map { preferences ->
            preferences[ACCESS_TOKEN] ?: ""
        }

    override val refreshToken = dataStore.data
        .catch {
            if (it is IOException) {
                Log.i(TAG, "Error reading preferences")
                emit(emptyPreferences())
            } else {
                it
            }
        }.map { preferences ->
            preferences[REFRESH_TOKEN] ?: ""
        }

    override val userId = dataStore.data
        .catch {
            if (it is IOException) {
                Log.i(TAG, "Error reading preferences")
                emit(emptyPreferences())
            } else {
                it
            }
        }.map { preferences ->
            preferences[USER_ID] ?: ""
        }

    override suspend fun saveTokens(accessToken: String, refreshToke: String) {
        dataStore.edit { preferences ->
            preferences[ACCESS_TOKEN] = accessToken
            preferences[REFRESH_TOKEN] = refreshToke
        }
    }

    override suspend fun removeTokens() {
        dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}
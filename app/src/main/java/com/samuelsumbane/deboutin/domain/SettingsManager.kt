package com.samuelsumbane.deboutin.domain

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json


private val Context.dataStore by preferencesDataStore("settings")
class SettingsManager(val context: Context) {

    val theme = stringPreferencesKey("theme")
    val idiom = stringPreferencesKey("idiom")
    val currency = stringPreferencesKey("currency")

    suspend fun readSavedStringsValues(field: Preferences.Key<String>): String {
        val pref = context.dataStore.data.first()
        return pref[field] ?: ""
    }

    suspend fun saveStringsValues(field: Preferences.Key<String>, value: String) {
        context.dataStore.edit { pref ->
            pref[field] = value
        }
    }
}
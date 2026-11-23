package com.samuelsumbane.deboutin.domain

import android.R.attr.value
import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map


private val Context.dataStore by preferencesDataStore("settings")
class SettingsManager(val context: Context) {

    val theme = stringPreferencesKey("theme")
    val currency = stringPreferencesKey("currency")
    val sortDebitsOption = intPreferencesKey("sort_debits_option")
    val lockApp = booleanPreferencesKey("lock_app")
    val app_pin = intPreferencesKey("app_pin")

    suspend fun readSavedStringsValues(field: Preferences.Key<String>): String? {
        val pref = context.dataStore.data.first()
        return pref[field]
    }

    suspend fun readSavedIntValues(field: Preferences.Key<Int>): Int {
        val pref = context.dataStore.data.first()
        return pref[field]?.toInt() ?: 0
    }

    suspend fun readBooleanValues(field: Preferences.Key<Boolean>): Boolean {
        val pref = context.dataStore.data.first()
        return pref[field] ?: false
    }

    suspend fun readStringValuesFlow(
        field: Preferences.Key<String>,
        defaultValue: String
    ): Flow<String> {
        return context.dataStore.data.map { prefs ->
            prefs[field] ?: defaultValue
        }
    }

/*    suspend fun saveStringsValues(field: Preferences.Key<String>, value: String) {
        context.dataStore.edit { pref ->
            pref[field] = value
        }
    }

    suspend fun saveIntValues(field: Preferences.Key<Int>, value: Int) {
        context.dataStore.edit { pref ->
            pref[field] = value
        }
    }*/

    suspend fun <T> saveValue(field: Preferences.Key<T>, value: T) {
        context.dataStore.edit { pref ->
            pref[field] = value
        }
    }

}
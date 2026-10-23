package com.samuelsumbane.deboutin.domain.repository

interface SettingsRepository {
    suspend fun getTheme(): String
    suspend fun getIdiom(): String
    suspend fun getCurrency(): String
    suspend fun saveTheme(theme: String)
    suspend fun saveIdiom(idiom: String)
    suspend fun saveCurrency(currency: String)
}
package com.samuelsumbane.deboutin.domain.repository

import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    suspend fun getTheme(): Flow<String>
    suspend fun getCurrency(): String
    suspend fun saveTheme(theme: String)
    suspend fun saveCurrency(currency: String)
    suspend fun getSortDebitsOptionIndex(): Int
    suspend fun saveSortDebitsOptionIndex(optionIndex: Int)
}
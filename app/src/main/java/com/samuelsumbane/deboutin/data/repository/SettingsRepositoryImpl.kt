package com.samuelsumbane.deboutin.data.repository

import com.samuelsumbane.deboutin.domain.SettingsManager
import com.samuelsumbane.deboutin.domain.repository.SettingsRepository

class SettingsRepositoryImpl(
    private val manager: SettingsManager
) : SettingsRepository {
    override suspend fun getTheme(): String {
        return manager.readSavedStringsValues(manager.theme)
    }

    override suspend fun getIdiom(): String {
        return manager.readSavedStringsValues(manager.idiom)
    }

    override suspend fun getCurrency(): String {
        return manager.readSavedStringsValues(manager.currency)
    }

    override suspend fun saveTheme(theme: String) {
        manager.saveStringsValues(manager.theme, theme)
    }

    override suspend fun saveIdiom(idiom: String) {
        manager.saveStringsValues(manager.idiom, idiom)
    }

    override suspend fun saveCurrency(currency: String) {
        manager.saveStringsValues(manager.currency, currency)
    }
}
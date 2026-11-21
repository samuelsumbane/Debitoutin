package com.samuelsumbane.deboutin.data.repository

import com.samuelsumbane.deboutin.core.AppMode
import com.samuelsumbane.deboutin.data.currencyList
import com.samuelsumbane.deboutin.domain.SettingsManager
import com.samuelsumbane.deboutin.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow

class SettingsRepositoryImpl(
    private val manager: SettingsManager
) : SettingsRepository {
    override suspend fun getTheme(): Flow<String> {
        return manager.readStringValuesFlow(manager.theme, AppMode.SYSTEM.value)
    }

    override suspend fun getCurrency(): String {
        return manager.readSavedStringsValues(manager.currency) ?: currencyList.first()
    }

    override suspend fun saveTheme(theme: String) {
        manager.saveStringsValues(manager.theme, theme)
    }

    override suspend fun saveCurrency(currency: String) {
        manager.saveStringsValues(manager.currency, currency)
    }

    override suspend fun getSortDebitsOptionIndex(): Int {
        return manager.readSavedIntValues(manager.sortDebitsOption) ?: 0
    }

    override suspend fun saveSortDebitsOptionIndex(optionIndex: Int) {
        manager.saveIntValues(manager.sortDebitsOption, optionIndex)
    }

}
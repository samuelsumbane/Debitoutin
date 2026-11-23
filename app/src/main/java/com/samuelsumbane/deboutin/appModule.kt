package com.samuelsumbane.deboutin

import androidx.room.Room
import com.samuelsumbane.deboutin.data.repository.DebitRepositoryImpl
import com.samuelsumbane.deboutin.data.repository.SettingsRepositoryImpl
import com.samuelsumbane.deboutin.domain.SettingsManager
import com.samuelsumbane.deboutin.domain.repository.DebitRepository
import com.samuelsumbane.deboutin.domain.repository.SettingsRepository
import com.samuelsumbane.deboutin.presentation.debitspage.DebitViewModel
import com.samuelsumbane.deboutin.presentation.lockpage.LockAppViewModel
import com.samuelsumbane.deboutin.presentation.mainPage.HomePageViewModel
import com.samuelsumbane.deboutin.presentation.settings.SettingsViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "deboutin_database"
        ).build()
    }

    single {
        get<AppDatabase>().debitDao()
    }

    single { SettingsManager(androidContext()) }
    single<DebitRepository> { DebitRepositoryImpl(get()) }
    single<SettingsRepository> { SettingsRepositoryImpl(get()) }
    // Domain

    //ViewModel
    viewModel { HomePageViewModel(get()) }
    viewModel { DebitViewModel(get()) }
    viewModel { SettingsViewModel(get()) }
    viewModel { LockAppViewModel(get()) }

}

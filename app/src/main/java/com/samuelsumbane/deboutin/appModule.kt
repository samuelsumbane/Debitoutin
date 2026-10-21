package com.samuelsumbane.deboutin

import androidx.room.Room
import com.samuelsumbane.deboutin.data.repository.DebitRepositoryImpl
import com.samuelsumbane.deboutin.domain.repository.DebitRepository
import com.samuelsumbane.deboutin.presentation.debitspage.DebitViewModel
import com.samuelsumbane.deboutin.presentation.mainPage.MainPageViewModel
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

    single<DebitRepository> { DebitRepositoryImpl(get()) }
    // Domain

    //ViewModel
    viewModel { MainPageViewModel(get()) }
    viewModel { DebitViewModel(get()) }

}

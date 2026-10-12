package com.samuelsumbane.deboutin

import com.samuelsumbane.deboutin.data.repository.DebitRepositoryImpl
import com.samuelsumbane.deboutin.domain.repository.DebitRepository
import com.samuelsumbane.deboutin.presentation.debitspage.DebitViewModel
import com.samuelsumbane.deboutin.presentation.mainPage.MainPageViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single<DebitRepository> { DebitRepositoryImpl() }
    // Domain

    //ViewModel
    viewModel { MainPageViewModel(get()) }
    viewModel { DebitViewModel(get()) }

}

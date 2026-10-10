package com.samuelsumbane.deboutin

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class Deboutin : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@Deboutin)
            modules(appModule)
        }
    }
}
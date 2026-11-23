package com.samuelsumbane.deboutin

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.navigator.Navigator
import com.samuelsumbane.deboutin.presentation.debitspage.DebitPageScreen
import com.samuelsumbane.deboutin.presentation.mainPage.HomePageScreen
import com.samuelsumbane.deboutin.presentation.mainPage.LockPageScreen
import com.samuelsumbane.deboutin.presentation.settings.SettingsPage
import com.samuelsumbane.deboutin.presentation.settings.SettingsScreen
import com.samuelsumbane.deboutin.presentation.settings.SettingsViewModel
import com.samuelsumbane.deboutin.ui.composables.Loading
import com.samuelsumbane.deboutin.ui.theme.DeboutinTheme
import org.koin.compose.viewmodel.koinViewModel
import java.util.Locale

class MainActivity : AppCompatActivity() {
    override fun attachBaseContext(newBase: Context) {
        val locales = AppCompatDelegate.getApplicationLocales()
        val locale = if (!locales.isEmpty) locales[0] else Locale.getDefault()
        val config = Configuration(newBase.resources.configuration).apply {
            setLocale(locale)
        }
        super.attachBaseContext(newBase.createConfigurationContext(config))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settingViewModel = koinViewModel<SettingsViewModel>()
            val settingsUiState by settingViewModel.settingUiState.collectAsStateWithLifecycle()
            val isDarkMode = when (settingsUiState.theme) {
                "Dark" -> true
                "Light" -> false
                else -> isSystemInDarkTheme()
            }

            DeboutinTheme(
                darkTheme = isDarkMode
            ) {
//                Navigator(HomePageScreen())
//                Navigator(DebitPageScreen())
                Navigator(LockPageScreen())
            }
        }
    }
}
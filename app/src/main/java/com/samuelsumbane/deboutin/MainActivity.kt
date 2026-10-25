package com.samuelsumbane.deboutin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.navigator.Navigator
import com.samuelsumbane.deboutin.presentation.debitspage.DebitPageScreen
import com.samuelsumbane.deboutin.presentation.mainPage.HomePageScreen
import com.samuelsumbane.deboutin.presentation.settings.SettingsScreen
import com.samuelsumbane.deboutin.presentation.settings.SettingsViewModel
import com.samuelsumbane.deboutin.ui.composables.Loading
import com.samuelsumbane.deboutin.ui.theme.DeboutinTheme
import org.koin.compose.viewmodel.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settingViewModel = koinViewModel<SettingsViewModel>()
            val settingsUiState by settingViewModel.settingUiState.collectAsStateWithLifecycle()

            if (settingsUiState.theme.isBlank()) {
                Loading()
            } else {
                val isDarkMode = when (settingsUiState.theme) {
                    "Dark" -> true
                    "Light" -> false
                    else -> isSystemInDarkTheme()
                }

                DeboutinTheme(
                    darkTheme = isDarkMode
                ) {
                    Navigator(SettingsScreen())
                }
            }
        }
    }
}
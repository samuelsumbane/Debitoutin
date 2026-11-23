package com.samuelsumbane.deboutin.presentation.settings

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.core.screen.Screen
import com.samuelsumbane.deboutin.R
import com.samuelsumbane.deboutin.core.AppMode
import com.samuelsumbane.deboutin.core.limitStringTo
import com.samuelsumbane.deboutin.data.currencyList
import com.samuelsumbane.deboutin.ui.composables.AppContainer
import com.samuelsumbane.deboutin.ui.composables.AppHorizontalDivider
import com.samuelsumbane.deboutin.ui.composables.ConfigItem
import com.samuelsumbane.deboutin.ui.composables.NavigationBar
import com.samuelsumbane.deboutin.ui.composables.SelectBox
import com.samuelsumbane.deboutin.ui.normalCutShape
import org.koin.compose.viewmodel.koinViewModel

class SettingsScreen : Screen {
    @Composable
    override fun Content() {
        SettingsPage()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsPage() {
    val settingsViewModel = koinViewModel<SettingsViewModel>()
    val settingsUiState by settingsViewModel.settingUiState.collectAsStateWithLifecycle()

    val stringMode = stringResource(R.string.mode)
    val lightString = stringResource(R.string.light)
    val darkString = stringResource(R.string.dark)
    val systemString = stringResource(R.string.system)

    val modeOptions = mapOf(
        AppMode.LIGHT.value to lightString,
        AppMode.DARK.value to darkString,
        AppMode.SYSTEM.value to systemString
    )

    var expanded by remember { mutableStateOf(false) }

    val localesAndLanguages = mapOf(
        "en" to stringResource(R.string.en),
        "es" to stringResource(R.string.es),
        "pt" to stringResource(R.string.pt),
        "fr" to stringResource(R.string.fr)
    )

    val themeName = when (settingsUiState.theme) {
        AppMode.LIGHT.value -> lightString
        AppMode.DARK.value -> darkString
        else -> systemString
    }

    val idiom = AppCompatDelegate
        .getApplicationLocales()
        .get(0)
        ?.toLanguageTag()
        ?: "en"

    val pageTitle = stringResource(R.string.settings)

    Row {

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(text = pageTitle) },
                )
            },
            bottomBar = {
                NavigationBar(activePage = stringResource(R.string.settings).limitStringTo(8))
            }
        ) { paddingValues ->
            AppContainer(
                modifier = Modifier
                    .padding(paddingValues)
            ) {
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    LazyColumn(
                        modifier = Modifier
                            .padding(15.dp, 0.dp)
                            .fillMaxWidth(0.97f)
                            .background(
                                MaterialTheme.colorScheme.secondary.copy(0.5f),
                                shape = normalCutShape
                            )
                    ) {
                        items(1) {
                            ConfigItem(
                                title = stringResource(R.string.mode),
                                description = ""
                            ) {
                                SelectBox(
                                    selectedOption = themeName,
                                    optionList = listOf(lightString, darkString, systemString)
                                ) {
                                    val theme = when (it) {
                                        lightString -> AppMode.LIGHT.value
                                        darkString -> AppMode.DARK.value
                                        else -> AppMode.SYSTEM.value
                                    }
                                    settingsViewModel.onEvent(SettingsUiEvents.OnUpdateTheme(theme))
                                }
                            }

                            AppHorizontalDivider()

                            ConfigItem(
                                title = stringResource(R.string.language),
                                description = ""
                            ) {
                                SelectBox(
                                    selectedOption = localesAndLanguages[idiom] ?: stringResource(R.string.en),
                                    optionList = listOf(
                                        stringResource(R.string.en),
                                        stringResource(R.string.es),
                                        stringResource(R.string.fr),
                                        stringResource(R.string.pt)
                                    )
                                ) { returnedLocale ->
                                    val newLocale = localesAndLanguages.entries
                                        .first { it.value == returnedLocale }.key
                                    settingsViewModel.onEvent(SettingsUiEvents.OnUpdateIdiom(newLocale))
                                }
                            }
                            AppHorizontalDivider()

                            ConfigItem(
                                title = stringResource(R.string.currency),
                                description = ""
                            ) {
                                SelectBox(
                                    selectedOption = settingsUiState.currency,
                                    optionList = currencyList
                                ) {
                                    settingsViewModel.onEvent(SettingsUiEvents.OnUpdateCurrency(it))
                                }
                            }

                            ConfigItem(
                                title = "AppLock",
                                description = ""
                            ) {
                                TextButton(
                                    onClick = {

                                    }
                                ) {
                                    Text(text = "Protect app with PIN")
                                }
                            }
                        }
                    }
                }
            }
        }

    }
}

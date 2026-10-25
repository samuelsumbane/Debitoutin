package com.samuelsumbane.deboutin.presentation.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.samuelsumbane.deboutin.R
import com.samuelsumbane.deboutin.core.AppMode
import com.samuelsumbane.deboutin.data.currencyList
import com.samuelsumbane.deboutin.ui.composables.AppContainer
import com.samuelsumbane.deboutin.ui.composables.AppHorizontalDivider
import com.samuelsumbane.deboutin.ui.composables.ConfigItem
import com.samuelsumbane.deboutin.ui.composables.SelectBox
import com.samuelsumbane.deboutin.ui.normalCutShape
import org.koin.compose.viewmodel.koinViewModel

class SettingsScreen : Screen {
    @Composable
    override fun Content() {
        CommonSettingsPage()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommonSettingsPage() {
    val navigator = LocalNavigator.currentOrThrow
    var showModeDialog by remember { mutableStateOf(false) }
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

    var appLanguage by remember { mutableStateOf("") }
    appLanguage = localesAndLanguages[settingsUiState.idiom] ?: stringResource(R.string.en)

    var themeName = when (settingsUiState.theme) {
        AppMode.LIGHT.value -> lightString
        AppMode.DARK.value -> darkString
        else -> systemString
    }

    val scrollState = rememberScrollState()
    val pageTitle = stringResource(R.string.settings)

    Row {
//        AppSideBar(navigator, PageName.SETTINGS.value)

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(text = pageTitle) },
                    navigationIcon = {
                        IconButton(onClick = { navigator.pop() }) {
                            Icon(
                                painterResource(R.drawable.arrow_back),
                                contentDescription = "Go back"
                            )
                        }
                    },
                )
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
                                description = stringResource(R.string.mode_description)
                            ) {
                                SelectBox(
                                    selectedOption = settingsUiState.theme,
                                    optionList = AppMode.entries.map { it.value }
                                ) {
                                    settingsViewModel.onEvent(SettingsUiEvents.OnUpdateTheme(it))
                                }
                            }

                            AppHorizontalDivider()

                            ConfigItem(
                                title = stringResource(R.string.language),
                                description = stringResource(R.string.language_description)
                            ) {
                                SelectBox(
                                    selectedOption = settingsUiState.idiom,
                                    optionList = listOf(
                                        stringResource(R.string.en),
                                        stringResource(R.string.es),
                                        stringResource(R.string.fr),
                                        stringResource(R.string.pt)
                                    )
                                ) {
                                    settingsViewModel.onEvent(SettingsUiEvents.OnUpdateIdiom(it))
                                }
                            }
                            AppHorizontalDivider()

                            ConfigItem(
                                title = stringResource(R.string.currency),
                                description = stringResource(R.string.currency_description)
                            ) {
                                SelectBox(
                                    selectedOption = settingsUiState.currency,
                                    optionList = currencyList
                                ) {
                                    settingsViewModel.onEvent(SettingsUiEvents.OnUpdateCurrency(it))
                                }
                            }
                        }
                    }
                }
            }
        }

    }
}

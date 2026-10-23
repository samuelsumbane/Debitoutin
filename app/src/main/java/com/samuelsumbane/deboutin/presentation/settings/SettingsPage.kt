package com.samuelsumbane.deboutin.presentation.settings

import androidx.compose.ui.res.painterResource
import com.samuelsumbane.deboutin.R

package com.samuel.oremoschanganapt.ui_core

//import com.samuel.oremoschanganapt.ui_core.Configs.mode
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.PopupProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.samuel.oremoschanganapt.AditionalVerticalScroll
import com.samuel.oremoschanganapt.AppearanceScreen
import com.samuel.oremoschanganapt.createSettings
import com.samuel.oremoschanganapt.ui_core.globalComponents.AppSideBar
import com.samuel.oremoschanganapt.ui_core.globalComponents.ConfigColumn
import com.samuel.oremoschanganapt.ui_core.globalComponents.KeyValueTextRow
import com.samuel.oremoschanganapt.ui_core.globalComponents.LoadingScreen
import com.samuel.oremoschanganapt.ui_core.globalComponents.MinCircular
import com.samuel.oremoschanganapt.ui_core.globalComponents.RadioButtonDialog
import com.samuel.oremoschanganapt.ui_core.globalComponents.platformWidth
import com.samuel.oremoschanganapt.ui_core.globalComponents.textFontSize
import com.samuel.oremoschanganapt.domain.isDesktop
import com.samuel.oremoschanganapt.presentation.ConfigEntry
import com.samuel.oremoschanganapt.presentation.ConfigScreenViewModel
import com.samuel.oremoschanganapt.presentation.OremosLangsMap
import com.samuel.oremoschanganapt.presentation.home.SessionViewModel
import oremoschangana.composeapp.generated.resources.Res
import oremoschangana.composeapp.generated.resources.app_color
import oremoschangana.composeapp.generated.resources.appearance
import oremoschangana.composeapp.generated.resources.arrow_back
import oremoschangana.composeapp.generated.resources.configurations
import oremoschangana.composeapp.generated.resources.dark
import oremoschangana.composeapp.generated.resources.font_size
import oremoschangana.composeapp.generated.resources.huge
import oremoschangana.composeapp.generated.resources.language
import oremoschangana.composeapp.generated.resources.large
import oremoschangana.composeapp.generated.resources.light
import oremoschangana.composeapp.generated.resources.mode
import oremoschangana.composeapp.generated.resources.normal
import oremoschangana.composeapp.generated.resources.pt
import oremoschangana.composeapp.generated.resources.small
import oremoschangana.composeapp.generated.resources.system
import oremoschangana.composeapp.generated.resources.ts
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import java.util.Locale
import kotlin.collections.iterator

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
    val sessionViewMoel = koinViewModel<SessionViewModel>()

    val stringMode = stringResource(Res.string.mode)
    val lightString = stringResource(Res.string.light)
    val darkString = stringResource(Res.string.dark)
    val systemString = stringResource(Res.string.system)

    val modeOptions = mapOf(
        AppMode.LIGHT.value to lightString,
        AppMode.DARK.value to darkString,
        AppMode.SYSTEM.value to systemString
    )

    var expanded by remember { mutableStateOf(false) }

    val localesAndLanguages = mapOf(
        "pt" to stringResource(Res.string.pt),
        "ts" to stringResource(Res.string.ts)
    )

    var appLanguage by remember { mutableStateOf("") }
    appLanguage = localesAndLanguages[session.appLocale] ?: stringResource(Res.string.pt)

    //
    val configViewModel = remember { ConfigScreenViewModel(createSettings()) }

    LaunchedEffect(Unit) {
        val defaultConfigValues = configViewModel.loadConfigurations()
    }

    var themeName = when (session.themeMode) {
        AppMode.LIGHT.value -> lightString
        AppMode.DARK.value -> darkString
        else -> systemString
    }

    val scrollState = rememberScrollState()
    val pageTitle = stringResource(Res.string.configurations)

    Row {
        AppSideBar(navigator, PageName.SETTINGS.value)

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
            Box(
                Modifier
                    .padding(paddingValues)
                    .padding(end = 5.dp)
//            .background(Color.Blue)
                    .fillMaxSize(),
//                horizontalArrangement = Arrangement.Center
            ) {
                if (session.themeMode.isNotBlank()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.Center)
                            .fillMaxHeight(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(end = 12.dp)
                                .verticalScroll(scrollState)
                                .weight(1f),
//                                    contentAlignment = Alignment.CenterHorizontally
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Spacer(Modifier.height(50.dp))

                            Column(
                                modifier = Modifier.width(400.dp)
                            ) {

                                ConfigColumn(
                                    title = stringResource(Res.string.appearance),
                                    fontSize = session.fontSize
                                ) {
                                    KeyValueTextRow(key = stringMode, value = themeName, fontSize = session.fontSize) {
                                        showModeDialog = true
                                    }

                                    Row(
                                        modifier = Modifier
                                            .padding(10.dp)
                                            .fillMaxWidth()
                                            .height(30.dp)
                                            .clickable { navigator.push(AppearanceScreen()) },
                                        Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = stringResource(Res.string.app_color),
                                            fontSize = textFontSize(session.fontSize)
                                        )
                                        Row(
                                            Modifier
                                                .size(24.dp)
                                                .background(
                                                    color = session.themeColor,
                                                    shape = CircleShape
                                                )
                                        ) {}
                                    }
                                }

                                HorizontalDivider(Modifier.height(2.dp))

                                if (showModeDialog) {
                                    RadioButtonDialog(
                                        showDialog = showModeDialog,
                                        title = stringMode,
                                        options = modeOptions.values.toList(),
                                        selectedOption = themeName,
                                        color = session.themeColor,
                                        onOptionSelected = { option ->
                                            sessionViewMoel.setUserSession(themeMode = option)
                                            showModeDialog = false
                                            val newMode =
                                                modeOptions.entries.first { it.value == option }.key
                                            configViewModel.saveConfiguration(
                                                ConfigEntry.ThemeMode,
                                                newMode
                                            )
                                            themeName = option
                                            sessionViewMoel.setUserSession(themeMode = newMode)
//                                restartActivity(context)
                                        },
                                        onDismiss = { showModeDialog = false }
                                    )
                                }

                                ConfigColumn(title = "Preferências", fontSize = session.fontSize) {

                                    KeyValueTextRow(
                                        key = stringResource(Res.string.language),
                                        value = appLanguage,
                                        fontSize = session.fontSize
                                    ) {
                                        expanded = true
                                    }

                                    DropdownMenu(
                                        expanded = expanded,
                                        onDismissRequest = { expanded = false },
                                        properties = PopupProperties(focusable = true)
                                    ) {

                                        for ((locale, language) in localesAndLanguages) {
                                            DropdownMenuItem(
                                                text = { Text(text = language) },
                                                onClick = {
                                                    configViewModel.saveConfiguration(
                                                        ConfigEntry.Locale,
                                                        locale
                                                    )
                                                    Locale.setDefault(Locale(locale))
//                                                updateLocale(context, Locale(locale))
                                                    expanded = false
//                                    Log.d("applocale", "$locale")
//                                    restartActivity(context)
                                                }
                                            )
                                        }
                                    }
//                            }
                                }

                            }
                        }
                    }
                } else {
                    LoadingScreen()
                }
            }
        }
    }
}

package com.samuelsumbane.deboutin.presentation.mainPage

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.core.screen.Screen
import com.samuelsumbane.deboutin.R
import com.samuelsumbane.deboutin.presentation.debitspage.PageState
import com.samuelsumbane.deboutin.presentation.settings.SettingsViewModel
import com.samuelsumbane.deboutin.ui.composables.AppContainer
import com.samuelsumbane.deboutin.ui.composables.CircularContainer
import com.samuelsumbane.deboutin.ui.composables.HomePageTitle
import com.samuelsumbane.deboutin.ui.composables.Loading
import com.samuelsumbane.deboutin.ui.composables.NavigationBar
import org.koin.compose.viewmodel.koinViewModel

class HomePageScreen : Screen {
    @Composable
    override fun Content() {
       HomePage()
    }
}

@Composable
fun HomePage() {
    Scaffold(
         bottomBar = {
            NavigationBar(activePage = stringResource(R.string.home))
         }
    ) { innerPadding ->

        val mainViewModel = koinViewModel<HomePageViewModel>()
        val homeUiState by mainViewModel.homePageUiState.collectAsStateWithLifecycle()
        val settingViewModel = koinViewModel<SettingsViewModel>()
        val settingUiState by settingViewModel.settingUiState.collectAsStateWithLifecycle()

        LaunchedEffect(Unit) {
            settingViewModel.loadSettings()
            mainViewModel.getDebits()
        }

        when (homeUiState.pageState) {
            PageState.Data -> {
                AppContainer(Modifier.padding(innerPadding)) {
                    HomePageTitle(
                        modifier = Modifier
                            .padding(start = 50.dp, top = 20.dp)
                            .align(Alignment.TopStart)
                    )

                    Column(
                        modifier = Modifier
                            .padding()
                            .align(Alignment.Center)
                    ) {
                        CircularContainer(
                            amountsList = homeUiState.amountsToPay,
                            stringResource(R.string.amount_to_pay),
                            settingUiState.currency
                        )
                        Spacer(Modifier.fillMaxHeight(0.1f))
                        CircularContainer(
                            amountsList = homeUiState.amountsToBePaid,
                            stringResource(R.string.amount_to_be_paid),
                            settingUiState.currency
                        )
                    }
                }
            }

            PageState.Loading -> Loading()
        }
    }
}

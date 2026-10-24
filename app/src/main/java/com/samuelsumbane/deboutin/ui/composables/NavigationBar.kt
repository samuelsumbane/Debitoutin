package com.samuelsumbane.deboutin.ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.samuelsumbane.deboutin.R
import com.samuelsumbane.deboutin.presentation.debitspage.DebitPageScreen
import com.samuelsumbane.deboutin.presentation.mainPage.HomePageScreen
import com.samuelsumbane.deboutin.presentation.settings.SettingsScreen

@Composable
fun NavigationBar(activePage: String) {

    val navigator = LocalNavigator.currentOrThrow

    Row(
        modifier = Modifier
            .padding(5.dp)
            .fillMaxWidth()
//            .background(Color.Red)
        ,
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        NavButton(
            text = "Home",
            icon = painterResource(R.drawable.home),
            activePage = activePage
        ) {
            navigator.push(HomePageScreen())
        }

        NavButton(
            text = "Debits",
            icon = painterResource(R.drawable.payments),
            activePage = activePage
        ) {
            navigator.push(DebitPageScreen())
        }

        NavButton(
            text = stringResource(R.string.settings),
            icon = painterResource(R.drawable.settings),
            activePage = activePage
        ) {
            navigator.push(SettingsScreen())
        }
    }
}


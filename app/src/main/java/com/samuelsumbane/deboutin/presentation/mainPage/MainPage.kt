package com.samuelsumbane.deboutin.presentation.mainPage

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import com.samuelsumbane.deboutin.ui.composables.HomeMoneyCard
import com.samuelsumbane.deboutin.ui.composables.HomePageTitle

class HomePageScreen : Screen {
    @Composable
    override fun Content() {
       HomePage()
    }
}

@Composable
fun HomePage() {
    Scaffold(

    ) { innerPadding ->
        Box(
           modifier = Modifier
               .padding(innerPadding)
        ) {
            HomePageTitle(
                modifier = Modifier
                    .padding(start = 50.dp, top = 50.dp)
                    .align(Alignment.TopStart)
            )

            Column(
                modifier = Modifier
                    .padding()
                    .align(Alignment.Center)
            ) {
                HomeMoneyCard(10.0, "Amount to pay")
                HomeMoneyCard(30.0, "Amount to be paid")
            }


        }
    }
}
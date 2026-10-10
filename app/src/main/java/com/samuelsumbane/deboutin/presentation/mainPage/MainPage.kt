package com.samuelsumbane.deboutin.presentation.mainPage

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import com.samuelsumbane.deboutin.ui.composables.AppContainer
import com.samuelsumbane.deboutin.ui.composables.CircularContainer
import com.samuelsumbane.deboutin.ui.composables.HomePageTitle
import com.samuelsumbane.deboutin.ui.composables.NavigationBar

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
            NavigationBar(activePage = "Home")
         }
    ) { innerPadding ->
        AppContainer (Modifier.padding(innerPadding)) {
            HomePageTitle(
                modifier = Modifier
                    .padding(start = 50.dp, top = 50.dp)
                    .align(Alignment.TopStart)
            )

            Column(
                modifier = Modifier
                    .padding()
                    .align(Alignment.Center)
//                    .background(Color.Red)
            ) {
                CircularContainer(10.0, "Amount to pay")
                Spacer(Modifier.fillMaxHeight(0.1f))
                CircularContainer(30.0, "Amount to be paid")
            }
        }
    }
}

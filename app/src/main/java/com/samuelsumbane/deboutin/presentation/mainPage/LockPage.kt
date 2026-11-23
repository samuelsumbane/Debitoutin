package com.samuelsumbane.deboutin.presentation.mainPage

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.core.screen.Screen
import com.samuelsumbane.deboutin.presentation.lockpage.LockAppViewModel
import com.samuelsumbane.deboutin.ui.composables.AppButton
import com.samuelsumbane.deboutin.ui.composables.AppContainer
import com.samuelsumbane.deboutin.ui.minCutShape
import org.koin.androidx.compose.koinViewModel

class LockPageScreen : Screen {
    @Composable
    override fun Content() {
        LockPage()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LockPage() {

    val lockAppViewModel = koinViewModel<LockAppViewModel>()
    val lockAppUiState by lockAppViewModel.lockAppUiState.collectAsStateWithLifecycle()


    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Set PIN")} )
        }
    ) { innerPadding ->
        AppContainer(
            modifier = Modifier
                .padding(innerPadding)
        ) {


            Column(
                modifier = Modifier
                    .background(Color.Red)
                    .fillMaxWidth()
                    .align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
//                        .height(30.dp)
                        .border(1.dp, MaterialTheme.colorScheme.onBackground, minCutShape)
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = lockAppUiState.typedPIN)
                }

                Column(
                   modifier = Modifier
                       .padding(top = 40.dp)
                       .fillMaxWidth(0.7f)
//                       .background(Color.Green)
                ) {
                    listOf(
                        listOf("1", "2", "3"),
                        listOf("4", "4", "5"),
                        listOf("6", "7", "8"),
                        listOf("<-", "9", "Ok"),
                    ).forEach { numbers ->
                        Row(
                            modifier = Modifier
                                .padding(top = 20.dp, bottom = 10.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            numbers.forEach {
                                TextButton(
                                    onClick = {}
                                ) {
                                    Text(
                                        text = it,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 26.sp,
                                        color = MaterialTheme.colorScheme.onBackground
                                    )
                                }
                            }
                        }
                    }
                }


            }
        }
    }
}
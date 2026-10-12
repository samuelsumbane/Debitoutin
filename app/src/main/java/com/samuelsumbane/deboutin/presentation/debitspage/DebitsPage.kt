package com.samuelsumbane.deboutin.presentation.debitspage

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.samuelsumbane.deboutin.domain.model.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.ui.composables.NavigationBar
import org.koin.androidx.compose.koinViewModel

class DebitPageScreen : Screen {
    @Composable
    override fun Content() {
        DebitsPage()
    }
}

@Composable
fun DebitsPage() {
    Scaffold(
        bottomBar = {
            NavigationBar("Debits")
        }
    ) { innerPadding ->
        var selectedTabIndex by remember { mutableIntStateOf(0) }
        val tabs = listOf("In debits", "Out debits")
        val primaryColor = MaterialTheme.colorScheme.primary
        val debitsViewModel = koinViewModel<DebitViewModel>()
        val debitsUiState by debitsViewModel.debitsUiState.collectAsStateWithLifecycle()
        val navigator = LocalNavigator.currentOrThrow

        navigator.push(
            SingleDebitScreen(
                Debit(1, DebitType.In, "Alfredo", 23.0, 10.0, 13.0, 0L, 0L),
                debitsViewModel
            )
        )
        Row(modifier = Modifier.padding(innerPadding)) {
            Text("fdsa")
        }
    }
}
/*
        AppContainer(modifier = Modifier.padding(innerPadding)) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                TabRow(
                    selectedTabIndex = selectedTabIndex,
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth()
                        .height(100.dp)
                ) {
                    tabs.forEachIndexed { index, tab ->
                        Tab(
                            text = {
                                Text(
                                    text = tab,
                                    fontWeight = if (selectedTabIndex == index) FontWeight.SemiBold else FontWeight.Normal,
                                    color = if (selectedTabIndex == index) Color.White else primaryColor
                                )
                            },
                            selected = selectedTabIndex == index,
                            onClick = {
                                selectedTabIndex = index
                            },
                            modifier = Modifier
                                .background(
                                    color = if (selectedTabIndex == index) MaterialTheme.colorScheme.secondary else Color.Transparent,
                                    shape = RoundedCornerShape(8.dp),
                                ),
                            selectedContentColor = MaterialTheme.colorScheme.primary,
                        )
                    }
                }

                AnimatedContent(
                    targetState = selectedTabIndex,
                    transitionSpec = {
                        slideIntoContainer(
                            animationSpec = tween(400, easing = EaseIn), towards = Up
                        ).togetherWith(
                            slideOutOfContainer(
                                animationSpec = tween(450, easing = EaseOut), towards = Down
                            )
                        )
                    },
                ) { selectedTabIndex ->
                    Column(
                        modifier = Modifier.fillMaxSize(),
                    ) {
                        when (selectedTabIndex) {
                            0 -> TabContent(DebitType.In, debitsUiState.inDebits)
                            1 -> TabContent(DebitType.Out, debitsUiState.outDebits)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TabContent(
    debitType: DebitType,
    debitsList: List<Debit>
) {
    var textInputValue by remember { mutableStateOf("") }
    val navigator = LocalNavigator.currentOrThrow

    Row(
        modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        SearchInput(
            value = textInputValue, onValueChange = { textInputValue = it },
            placeholder = "Search ${debitType.debitName} debits",
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .height(45.dp)
        )
    }

    LazyColumn(
        modifier = Modifier
            .padding(top = 30.dp)
            .fillMaxHeight(1f)
    ) {
        items(debitsList) { debit ->
            DebitItem(debit.personName, debit.type, debit.amount) {
               navigator.push(SingleDebitScreen(debit))
            }
        }
    }*/
//}
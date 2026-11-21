package com.samuelsumbane.deboutin.presentation.debitspage

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion.Down
import androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion.Up
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.EaseIn
import androidx.compose.animation.core.EaseOut
import androidx.compose.animation.core.tween
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.samuelsumbane.deboutin.R
import com.samuelsumbane.deboutin.core.convertLongToDateTimeString
import com.samuelsumbane.deboutin.core.limitStringTo
import com.samuelsumbane.deboutin.data.DebitTab
import com.samuelsumbane.deboutin.data.currencyList
import com.samuelsumbane.deboutin.domain.entities.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.domain.model.SortOption
import com.samuelsumbane.deboutin.presentation.settings.SettingUiState
import com.samuelsumbane.deboutin.presentation.settings.SettingsViewModel
import com.samuelsumbane.deboutin.ui.composables.AppButton
import com.samuelsumbane.deboutin.ui.composables.AppContainer
import com.samuelsumbane.deboutin.ui.composables.AppOutlinedButton
import com.samuelsumbane.deboutin.ui.composables.DebitItem
import com.samuelsumbane.deboutin.ui.composables.DoubleInputField
import com.samuelsumbane.deboutin.ui.composables.ErrorText
import com.samuelsumbane.deboutin.ui.composables.Loading
import com.samuelsumbane.deboutin.ui.composables.Modal
import com.samuelsumbane.deboutin.ui.composables.NavigationBar
import com.samuelsumbane.deboutin.ui.composables.OptionsIcon
import com.samuelsumbane.deboutin.ui.composables.RadiosOptions
import com.samuelsumbane.deboutin.ui.composables.SearchInput
import com.samuelsumbane.deboutin.ui.composables.SelectBox
import com.samuelsumbane.deboutin.ui.composables.SortDebitOptions
import com.samuelsumbane.deboutin.ui.composables.TextInput
import com.samuelsumbane.deboutin.ui.composables.toastAlert
import com.samuelsumbane.deboutin.ui.minCutShape
import org.koin.androidx.compose.koinViewModel

class DebitPageScreen() : Screen {
    @Composable
    override fun Content() {
        DebitsPage()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DebitsPage() {
    val tabs = listOf(
        stringResource(R.string.all),
        stringResource(R.string.in_debits),
        stringResource(R.string.out_debits),
        )
    val primaryColor = MaterialTheme.colorScheme.primary
    val debitsViewModel = koinViewModel<DebitViewModel>()
    val debitsUiState by debitsViewModel.debitsUiState.collectAsStateWithLifecycle()
    val settingViewModel = org.koin.compose.viewmodel.koinViewModel<SettingsViewModel>()
    val settingUiState by settingViewModel.settingUiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        settingViewModel.loadSettings()
        debitsViewModel.fillDefaultValues(settingUiState.currency)
    }

    var textInputValue by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("") },
                actions = {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        SearchInput(
                            value = textInputValue,
                            onValueChange = { textInputValue = it },
                            placeholder = stringResource(R.string.search_debit),
                            modifier = Modifier
                                .fillMaxWidth(0.85f)
                        )
                        IconButton(
                            onClick = { debitsViewModel.enabledToShowPageOptions(!debitsUiState.showDebitsPageOptions) }
                        ) { OptionsIcon() }
                    }

                }
            )

        },
        bottomBar = {
            NavigationBar(stringResource(R.string.debits))
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    debitsViewModel.changeModalVisibility(true)
                },
                containerColor = MaterialTheme.colorScheme.secondary.copy(0.8f),
                contentColor = Color.White,
                shape = minCutShape,
            ) {
                Icon(
                    painter = painterResource(R.drawable.add),
                    contentDescription = "add debit",
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }
        },
    ) { innerPadding ->

        val debitsList = when (debitsUiState.selectedTabIndex) {
            0 -> debitsUiState.allDebits
            1 -> debitsUiState.inDebits
            else -> debitsUiState.outDebits
        }

        val foundDebitsList = remember(debitsList, textInputValue, settingUiState.sortDebitsOptionIdex) {
            val preProcessedData =
                if (textInputValue.isBlank()) debitsList
                else {
                    debitsList.filter { it.debtor.contains(textInputValue, ignoreCase = true) || it.amount.toString().contains(textInputValue) }
                }

            when (settingUiState.sortDebitsOptionIdex) {
                1 -> preProcessedData.sortedByDescending { it.createdAt }
                2 -> preProcessedData.sortedByDescending { it.amount }
                3 -> preProcessedData.sortedBy { it.amount }
                4 -> preProcessedData.sortedBy { it.debtor }
                5 -> preProcessedData.sortedByDescending { it.debtor }
                else -> preProcessedData
            }
        }

        AppContainer(
            modifier = Modifier.padding(innerPadding)
        ) {
            if (debitsUiState.showDebitsPageOptions) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable { debitsViewModel.enabledToShowPageOptions(false) }
                        .background(MaterialTheme.colorScheme.onBackground.copy(0.4f))
                        .zIndex(5f)
                ) {
                    Column(
                        modifier = Modifier
                            .padding(top = 5.dp, end = 8.dp)
                            .fillMaxWidth(0.4f)
                            .align(Alignment.TopEnd)
                            .background(MaterialTheme.colorScheme.background, minCutShape)
                            .padding(5.dp)
                    ) {
                        /*DropdownMenuItem(
                            text = { Text("Group by name", color = MaterialTheme.colorScheme.onBackground) },
                            onClick = {
                                debitsViewModel.enabledToShowSortDebitOptions(true)
                            }
                        )*/

                        DropdownMenuItem(
                            text = { Text("Sort by", color = MaterialTheme.colorScheme.onBackground) },
                            onClick = {
                                debitsViewModel.enabledToShowPageOptions(false)
                                debitsViewModel.enabledToShowSortDebitOptions(true)
                            }
                        )

                    }
                }
            }

            Column(
                modifier = Modifier.fillMaxSize()
            ) {

                when(debitsUiState.pageStae) {
                    PageState.Data -> {
                        TabRow(
                            selectedTabIndex = debitsUiState.selectedTabIndex,
                            indicator = { Column(modifier = Modifier.height(10.dp)) { } },
                            modifier = Modifier
                                .padding(10.dp)
                                .fillMaxWidth()
                        ) {
                            tabs.forEachIndexed { index, tab ->
                                Tab(
                                    text = {
                                        Text(
                                            text = tab.limitStringTo(12),
                                            fontWeight = if (debitsUiState.selectedTabIndex == index) FontWeight.SemiBold else FontWeight.Normal,
                                            color = if (debitsUiState.selectedTabIndex == index) {
                                                Color.White
                                            } else {
                                                if (debitsUiState.selectedTabIndex == 0 || debitsUiState.selectedTabIndex == 1) primaryColor
                                                else Color.Red
                                            }
                                        )
                                    },
                                    selected = debitsUiState.selectedTabIndex == index,
                                    onClick = {
                                        debitsViewModel.changeContentTab(index)
                                    },
                                    modifier = Modifier
                                        .background(
                                            color =
                                                if (debitsUiState.selectedTabIndex == index) {
                                                    when (debitsUiState.selectedTabIndex) {
                                                        0 -> MaterialTheme.colorScheme.secondary
                                                        1 -> MaterialTheme.colorScheme.primary
                                                        else -> Color.Red
                                                    }
                                                } else Color.Transparent,
                                            shape = minCutShape
                                        )
                                        .padding(0.dp)
                                    ,
                                )
                            }
                        }

                        AnimatedContent(
                            targetState = debitsUiState.selectedTabIndex,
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
                                TabContent(
                                    debitType = DebitTab.entries.first { it.tabIndex == selectedTabIndex }.debitType,
                                    selectedTabIndex = selectedTabIndex,
                                    foundDebitsList,
                                    debitsViewModel,
                                    debitsUiState,
                                    debitsList,
                                    settingUiState,
                                    settingViewModel
                                )
                            }
                        }
                    }
                    PageState.Loading -> Loading()
                }
            }
        }
    }
}

@Composable
fun TabContent(
    debitType: DebitType,
    selectedTabIndex: Int,
    foundDebitsList: List<Debit>,
    debitViewModel: DebitViewModel,
    debitsUiState: DebitsUiState,
    debitList: List<Debit>,
    settingUiState: SettingUiState,
    settingsViewModel: SettingsViewModel

) {
    val navigator = LocalNavigator.currentOrThrow
    debitViewModel.onEvent(
        DebitUiEvents.OnFillForm(
            selectedTabIndex = selectedTabIndex,
//            debitType = debitType
        )
    )
    val context = LocalContext.current
    var currentDebitType by remember { mutableStateOf(debitType) }

    if (foundDebitsList.isEmpty()) {
        Row(
            modifier = Modifier
                .fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(R.string.no_debit_found),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .padding(top = 30.dp)
                .fillMaxHeight(0.90f)
        ) {
            items(foundDebitsList) { debit ->
                DebitItem(
                    debit.debtor, debit.type,
                    debit.amount,
                    currency = debit.currency,
                    paymentComplete = debit.paidAmount >= debit.amount,
                    datetime = convertLongToDateTimeString(debit.createdAt),
                    remainingAmount = debit.remainingAmount
                ) {
                    navigator.push(SingleDebitScreen(debit, debitViewModel))
                }
            }
        }
        Row(
           modifier = Modifier
               .fillMaxWidth()
               .padding(10.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "${foundDebitsList.size} ${stringResource(R.string.of)} ${debitList.size}",
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 12.sp,
            )
        }
        if (debitsUiState.showSortDebitsOptions) {
            Modal(
                onDismiss = {
                    debitViewModel.enabledToShowSortDebitOptions(false)
                },
            ) {
                val sortDebitsOptionIndexId = SortOption.entries.firstOrNull { it.index == settingUiState.sortDebitsOptionIdex }?.textId ?: R.string.largest_amount_first

                SortDebitOptions(selectedOption = stringResource(sortDebitsOptionIndexId)) { index ->
                   settingsViewModel.saveSortDebitsOptionIndex(index)
                   debitViewModel.enabledToShowSortDebitOptions(false)
                }
            }
        }
    }

    if (debitsUiState.showModal) {
        Modal(
            title = if (debitsUiState.debitType == DebitType.In) stringResource(R.string.add_in_debit) else stringResource(R.string.add_out_debit),
            onDismiss = { debitViewModel.changeModalVisibility(false) }
        ) {
            LazyColumn(
                modifier = Modifier
                    .padding(5.dp)
                    .fillMaxHeight(0.75f),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                items(1) {
                    RadiosOptions(
                        activeDebit = currentDebitType
                    ) { newDebitType ->
                        currentDebitType = newDebitType
                        debitViewModel.onEvent(DebitUiEvents.OnFillForm(debitType = newDebitType))
//                        debitViewModel.changeDebitType(DebitType.Out)
//                        debitViewModel.toogleDebitType()
                    }


                    TextInput(
                        label = if (currentDebitType == DebitType.In) stringResource(R.string.debtor) else stringResource(
                            R.string.creditor
                        ),
                        value = debitsUiState.personName,
                        capitalization = KeyboardCapitalization.Words
                    ) { debitViewModel.onEvent(DebitUiEvents.OnFillForm(personName = it)) }
                    debitsUiState.personNameError?.let { personNameError ->
                        ErrorText(stringResource(personNameError))
                    }

                    DoubleInputField(
                        label = stringResource(R.string.amount),
                        value = debitsUiState.debitAmount
                    ) { debitViewModel.onEvent(DebitUiEvents.OnFillForm(debitAmount = it)) }
                    debitsUiState.amountError?.let { amountError ->
                        ErrorText(stringResource(amountError))
                    }

                    SelectBox(
                        label = stringResource(R.string.currency),
                        selectedOption = debitsUiState.currency,
                        optionList = currencyList,
                        modifier = Modifier
                            .padding(10.dp, 0.dp)
                    ) { debitViewModel.onEvent(DebitUiEvents.OnFillForm(currency = it)) }

                    TextInput(
                        label = stringResource(R.string.phone_number_optional),
                        value = debitsUiState.phoneNumber,
                        keyboardType = KeyboardType.Phone
                    ) { debitViewModel.onEvent(DebitUiEvents.OnFillForm(phoneNumber = it)) }

                    TextInput(
                        label = stringResource(R.string.description_option),
                        value = debitsUiState.description,
                    ) { debitViewModel.onEvent(DebitUiEvents.OnFillForm(description = it)) }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Text(
                            text = "${debitsUiState.descriptionLen}/${debitViewModel.descriptionMaxLen}",
                            fontSize = 10.sp,
                            modifier = Modifier
                                .padding(end = 10.dp)
                        )
                    }

                    Row(
                        modifier = Modifier
                            .padding(top = 9.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AppOutlinedButton(text = stringResource(R.string.cancel)) {
                            debitViewModel.changeModalVisibility(false)
                        }

                        AppButton(text = stringResource(R.string.add)) {
                            debitViewModel.onEvent(DebitUiEvents.OnAddDebit)
                        }
                    }
                }
            }
        }
    }

    if (debitsUiState.toastCode == 200) {
        toastAlert(context, stringResource(R.string.debit_added_successfully))
        debitViewModel.setToastCode(0)
    }

}
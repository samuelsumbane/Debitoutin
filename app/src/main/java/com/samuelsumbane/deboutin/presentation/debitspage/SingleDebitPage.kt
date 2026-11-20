package com.samuelsumbane.deboutin.presentation.debitspage

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.samuelsumbane.deboutin.R
import com.samuelsumbane.deboutin.core.convertLongToDateTimeString
import com.samuelsumbane.deboutin.core.moneyFormat
import com.samuelsumbane.deboutin.domain.entities.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.presentation.dialNumber
import com.samuelsumbane.deboutin.presentation.settings.SettingUiState
import com.samuelsumbane.deboutin.ui.bigCutShape
import com.samuelsumbane.deboutin.ui.composables.AppButton
import com.samuelsumbane.deboutin.ui.composables.AppContainer
import com.samuelsumbane.deboutin.ui.composables.AppOutlinedButton
import com.samuelsumbane.deboutin.ui.composables.DoubleInputField
import com.samuelsumbane.deboutin.ui.composables.ErrorText
import com.samuelsumbane.deboutin.ui.composables.Loading
import com.samuelsumbane.deboutin.ui.composables.Modal
import com.samuelsumbane.deboutin.ui.composables.toastAlert
import com.samuelsumbane.deboutin.ui.theme.softGreen
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds


class SingleDebitScreen(
    val debit: Debit,
    val debitViewModel: DebitViewModel,
    val settingsUiState: SettingUiState
) : Screen {
    @Composable
    override fun Content() {
        SingleDebitPage(debit, debitViewModel, settingsUiState)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SingleDebitPage(
    debit: Debit,
    debitViewModel: DebitViewModel,
    settingsUiState: SettingUiState
) {
    val navigator = LocalNavigator.currentOrThrow
    val singleDebitUiState by debitViewModel.debitsUiState.collectAsStateWithLifecycle()
    var toPayAmount by remember { mutableStateOf<Double?>(0.0) }

    val coroutine = rememberCoroutineScope()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        debitViewModel.setSingleDebit(debit)
    }

    Scaffold (
        topBar = {
            TopAppBar(
                title = { Text("") },
                navigationIcon = {
                    IconButton(
                        onClick = { navigator.pop() }
                    ) {
                        Icon(painterResource(R.drawable.arrow_back), "Navigate up")
                    }
                }
            )
        },
    )  { innerPadding ->
        singleDebitUiState.actualDebit?.let { actualDebit ->
            AppContainer(modifier = Modifier.padding(innerPadding)) {
                Column(
                    modifier = Modifier
                        .padding(20.dp)
                        .fillMaxWidth()
                        .background(
                            MaterialTheme.colorScheme.background.copy(0.2f),
                            shape = bigCutShape
                        )
                        .align(Alignment.Center)
                        .border(
                            width = 1.dp,
                            color = if (actualDebit.paidAmount >= actualDebit.amount) softGreen
                                else if (debit.type == DebitType.In) Color(0xFF4DA1E2) else Color.Red,
                            shape = bigCutShape
                        )
                ) {
                    Text(
                        text = debit.debtor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 19.sp,
                        modifier = Modifier
                            .padding(25.dp, 13.dp)
                    )
                    val createdAt = convertLongToDateTimeString(debit.createdAt)
                    val modifiedAt = convertLongToDateTimeString(actualDebit.modifiedAt)

                    val passedTimeInDuration =
                        (System.currentTimeMillis() - debit.createdAt).milliseconds
                    val passedTime =
                        when (passedTimeInDuration.inWholeHours.toInt()) {
                            0 -> "${passedTimeInDuration.inWholeMinutes % 60}Min"
                            in 1..24 -> "${passedTimeInDuration.inWholeHours}H ${passedTimeInDuration.inWholeMinutes % 60}Min"
                            else -> "${passedTimeInDuration.inWholeDays} ${stringResource(R.string.days)}"
                        }

                    val debitTypeName = when (debit.type) {
                        DebitType.In -> stringResource(R.string.In)
                        DebitType.Out -> stringResource(R.string.out)
                    }

                    listOf(
                        stringResource(R.string.type),
                        stringResource(R.string.amount),
                        stringResource(R.string.paid_amount),
                        stringResource(R.string.remaining_amount),
                        stringResource(R.string.description),
                        stringResource(R.string.phone),
                        stringResource(R.string.created_at),
                        stringResource(R.string.passed_time),
                        stringResource(R.string.modified_at)
                    )
                        .zip(
                            listOf(
                                debitTypeName,
                                "${actualDebit.amount.moneyFormat()} ${actualDebit.currency}",
                                "${actualDebit.paidAmount.moneyFormat()} ${actualDebit.currency}",
                                "${actualDebit.remainingAmount.moneyFormat()} ${actualDebit.currency}",
                                debit.description,
                                debit.phoneNumber,
                                createdAt,
                                passedTime,
                                modifiedAt
                            )
                        )
                        .forEachIndexed { index, pair ->
                            Row(
                                modifier = Modifier
                                    .padding(15.dp, 8.dp)
                                    .fillMaxWidth()
                                    .padding(4.dp, 0.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = pair.first, modifier = Modifier.padding(end = 20.dp))
                                Text(
                                    text = pair.second.toString(),
                                    fontWeight = if (pair.first == "Name") FontWeight.Bold else FontWeight.Normal,
                                    textAlign = TextAlign.Justify,
                                    textDecoration = if (index == 5) TextDecoration.Underline else TextDecoration.None,
                                    modifier = Modifier
                                        .clickable {
                                            if (index == 5) {
                                                context.dialNumber(pair.second.toString())
                                            }
                                        }
                                )
                            }
                        }
                    HorizontalDivider(thickness = 1.dp, modifier = Modifier.padding(top = 20.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AppButton(
                            text = if (debit.type == DebitType.In) stringResource(R.string.receive) else stringResource(R.string.pay),
                            enabled = debit.paidAmount < debit.amount
                        ) {
                            coroutine.launch {
                                debitViewModel.changeSingleDebitModalVisibility(true)
                            }
                        }

                        AppButton(text = stringResource(R.string.delete), danger = true) {
                            debitViewModel.onEvent(DebitUiEvents.OnDeleteDebit(debit))
                            navigator.pop()
                        }
                    }
                }


                if (singleDebitUiState.showModalInSingleDebit) {
                    Modal(
                        title = stringResource(R.string.debt_repayment),
                        onDismiss = {
                            debitViewModel.changeSingleDebitModalVisibility(false)
                        }
                    ) {
                        Column(
                            modifier = Modifier
                                .background(MaterialTheme.colorScheme.background)
                                .padding(5.dp)
                        ) {
                            FormText(text = "${stringResource(R.string.remaining_amount)}: ${actualDebit.remainingAmount} ${debit.currency}")

                            DoubleInputField(
                                label = stringResource(R.string.amount),
                                value = toPayAmount,
                                onValueChange = { newValue ->
                                    toPayAmount = newValue
                                },
                                modifier = Modifier
                                    .padding(10.dp)
                                    .fillMaxWidth()
                            )

                            singleDebitUiState.remainingAmountError?.let { error ->
                                ErrorText(stringResource(error))
                            }

                            Row(
                                modifier = Modifier
                                    .padding(top = 20.dp, bottom = 8.dp)
                                    .fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceAround,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AppOutlinedButton(text = stringResource(R.string.cancel)) {
                                    coroutine.launch {
                                        toPayAmount = 0.0
                                        debitViewModel.changeSingleDebitModalVisibility(false)
                                    }
                                }
                                AppButton(
                                    text = if(debit.type == DebitType.In) stringResource(R.string.receive) else stringResource(R.string.pay),
                                    enabled = actualDebit.amount != actualDebit.paidAmount
                                ) {
                                    toPayAmount?.let { amountToPay ->
                                        if (amountToPay > 0.0) {
                                            debitViewModel.onEvent(
                                                DebitUiEvents.OnPayDebit(debit, amountToPay)
                                            )
                                            toPayAmount = 0.0
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (singleDebitUiState.toastCode == 201) {
                toastAlert(context, stringResource(R.string.payment_received))
                debitViewModel.setToastCode(0)
            }

        } ?: run {
            Loading()
        }
    }
}


@Composable
fun FormText(text: String) {
    Text(
        text = text,
        modifier = Modifier
            .padding(10.dp)
    )
}
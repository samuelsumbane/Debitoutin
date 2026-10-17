package com.samuelsumbane.deboutin.presentation.debitspage

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberStandardBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.samuelsumbane.deboutin.R
import com.samuelsumbane.deboutin.domain.model.Debit
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.ui.composables.AppButton
import com.samuelsumbane.deboutin.ui.composables.AppContainer
import com.samuelsumbane.deboutin.ui.composables.AppOutlinedButton
import com.samuelsumbane.deboutin.ui.composables.DoubleInputField
import kotlinx.coroutines.launch


class SingleDebitScreen(
    val debit: Debit,
    val debitViewModel: DebitViewModel
) : Screen {
    @Composable
    override fun Content() {
        SingleDebitPage(debit, debitViewModel)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SingleDebitPage(debit: Debit, debitViewModel: DebitViewModel) {
    val navigator = LocalNavigator.currentOrThrow
    val sheetState = rememberStandardBottomSheetState(
        initialValue = SheetValue.Hidden,
        skipHiddenState = false
    )
    val scaffoldState = rememberBottomSheetScaffoldState(
        bottomSheetState = sheetState
    )
    val singleDebitUiState by debitViewModel.debitsUiState.collectAsStateWithLifecycle()
    var toPayAmount by remember { mutableStateOf<Double?>(0.0) }

    val coroutine = rememberCoroutineScope()

    BottomSheetScaffold(
        scaffoldState = scaffoldState,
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
        sheetPeekHeight = 0.dp,
        sheetContent = {
            Column(
                modifier = Modifier
                    .padding(25.dp, 18.dp)
                    .background(MaterialTheme.colorScheme.secondary)
                    .padding(5.dp)
            ) {
                FormText("Remaining amount: ${debit.remainingAmount}")

                DoubleInputField(
                    label = "Amount to pay",
                    value = toPayAmount,
                    onValueChange = { newValue ->
                        toPayAmount = newValue
                    },
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth()
                )

                if (singleDebitUiState.remainingAmountError.isNotBlank()) {
                    Text(
                        text = singleDebitUiState.remainingAmountError,
                        color = Color.Red,
                        modifier = Modifier
                            .padding(0.dp, 10.dp)
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AppOutlinedButton(text = "Cancel") {
                        coroutine.launch {
                            toPayAmount = 0.0
                            scaffoldState.bottomSheetState.hide()
                        }
                    }
                    AppButton(text = "Pay") {
                        toPayAmount?.let { amountToPay ->
                            if (amountToPay > 0.0) {
                                debitViewModel.onEvent(
                                    DebitUiEvents.OnPayDebit(debit, amountToPay)
                                )
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.fillMaxHeight(0.5f))
        },
        sheetContainerColor = MaterialTheme.colorScheme.background.copy(0.8f),
        sheetContentColor = MaterialTheme.colorScheme.onBackground,
        sheetShape = RoundedCornerShape(0.dp)
    )  { innerPadding ->
        AppContainer(modifier = Modifier.padding(innerPadding)) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth()
                    .background(Color.Black.copy(0.5f), RoundedCornerShape(12.dp))
                    .align(Alignment.Center)
                    .border(
                        width = 0.5.dp,
                        color = if (debit.type == DebitType.In) Color(0xFF4DA1E2) else Color.Red,
                        shape = RoundedCornerShape(13.dp)
                    )
            ) {
                Text(
                    text = debit.personName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    modifier = Modifier
                        .padding(25.dp, 10.dp)
                )

                listOf("Type", "Amount", "Paid amount", "Remaining Amount", "Created At", "Modified At")
                    .zip(listOf(debit.type, debit.amount, debit.paidAmount, debit.remainingAmount, debit.createdAt, debit.modifiedAt)
                    )
                    .forEachIndexed { index, pair ->
                        Row(
                            modifier = Modifier
                                .padding(15.dp, 8.dp)
                                .fillMaxWidth()
                                .padding(4.dp, 0.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = pair.first)
                            Text(text = pair.second.toString(), fontWeight = if (pair.first == "Name") FontWeight.Bold else FontWeight.Normal)
                        }
                    }
                HorizontalDivider(thickness = 1.dp, modifier = Modifier.padding(top = 20.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AppButton(text = "Pay") {
                        coroutine.launch {
                            scaffoldState.bottomSheetState.expand()
                        }
                    }

                    AppButton(text = "Delete", danger = true) {
                        debitViewModel.onEvent(DebitUiEvents.OnDeleteDebit(debit.debitId))
                    }
                }
            }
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
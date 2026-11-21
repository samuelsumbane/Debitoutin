package com.samuelsumbane.deboutin.ui.composables

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.samuelsumbane.deboutin.R
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.domain.model.SortOption

@Composable
fun RadiosOptions(
    activeDebit: DebitType,
    onChangeDebitType: (DebitType) -> Unit
) {

    Column(
       modifier = Modifier
            .padding(10.dp)
           .fillMaxWidth()
    ) {

        Text(text = stringResource(R.string.type))

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {

            AppRadioButton(
                selected = activeDebit == DebitType.In,
                text = "In"
            ) {
                onChangeDebitType(DebitType.In)
            }

            AppRadioButton(
                selected = activeDebit == DebitType.Out,
                text = "Out"
            ) {
                onChangeDebitType(DebitType.Out)
            }
        }
    }
}

@Composable
fun AppRadioButton(
    selected: Boolean,
    text: String,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .clickable { onSelect() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onSelect,
            colors = RadioButtonDefaults.colors(
                selectedColor = MaterialTheme.colorScheme.primary
            ),
            modifier = Modifier.padding(end = 10.dp)
        )

        Text(text = text)
    }
}

@Composable
fun SortDebitOptions(
    selectedOption: String,
    onOptionClicked: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()
    ) {
        SortOption.entries.forEach { option ->
            val optionText = stringResource(option.textId)
            AppRadioButton(
                selected = selectedOption == optionText,
                text = optionText
            ) { onOptionClicked(option.index)}
        }

    }
}
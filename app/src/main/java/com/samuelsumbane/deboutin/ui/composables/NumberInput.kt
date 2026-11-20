package com.samuelsumbane.deboutin.ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun DoubleInputField(
    label: String,
    value: Double?,
    modifier: Modifier = Modifier,
    onValueChange: (Double?) -> Unit
) {
    var fieldValue by remember {
        mutableStateOf(TextFieldValue(value?.toString() ?: ""))
    }

    Column(
        modifier = Modifier
            .padding(8.dp, 5.dp)
            .fillMaxWidth()
    ) {
        Text(text = label)
        BasicTextField(
            value = fieldValue,
            onValueChange = { new ->
                val raw = new.text
                val cleaned = when {
                    fieldValue.text == "0.0" && raw.length > 3 -> raw.replace("0.0", "")
                    raw.matches(Regex("0[0-9]+.*")) -> raw.trimStart('0').ifEmpty { "0" }
                    else -> raw
                }

                fieldValue = new.copy(
                    text = cleaned,
                    selection = TextRange(cleaned.length)
                )

                onValueChange(cleaned.replace(",", ".").toDoubleOrNull())
            },
            textStyle = TextStyle(
                color = Color.White,
                textAlign = TextAlign.Left
            ),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = modifier
                .background(MaterialTheme.colorScheme.secondary.copy(0.8f))
                .fillMaxWidth()
                .padding(8.dp, 12.dp)
            ,
        )
    }
}

@Composable
fun TextInput(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    capitalization: KeyboardCapitalization = KeyboardCapitalization.Sentences,
    keyboardType: KeyboardType = KeyboardType.Text,
    onValueChange: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .padding(8.dp, 2.dp)
            .fillMaxWidth()
    ) {
        Text(text = label)
        BasicTextField(
            value = value,
            onValueChange = { onValueChange(it) },
            modifier = modifier
                .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.8f))
                .fillMaxWidth()
                .padding(8.dp, 12.dp),
            textStyle = TextStyle(
                color = Color.White,
                textAlign = TextAlign.Left
            ),
            cursorBrush = SolidColor(MaterialTheme.colorScheme.onBackground),
            keyboardOptions = KeyboardOptions(
                capitalization = capitalization,
                keyboardType = keyboardType
            ),
        )
    }
}

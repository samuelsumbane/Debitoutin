package com.samuelsumbane.deboutin.ui.composables

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.samuelsumbane.deboutin.core.moneyFormat

@Composable
fun MinText(
    text: String,
    color: Color = MaterialTheme.colorScheme.secondary
) {
    Text(
        text = text,
        fontSize = 13.sp,
        color = color
    )
}

@Composable
fun Money(amount: Double, currency: String) {
    Row(
       verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = currency,
            fontSize = 14.sp
        )

        Text(
            text = amount.moneyFormat(),
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Italic,
            fontSize = 17.sp
        )
    }
}
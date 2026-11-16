package com.samuelsumbane.deboutin.ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.samuelsumbane.deboutin.core.moneyFormat
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.ui.normalCutShape

@Composable
fun DebitItem(
    name: String,
    debitType: DebitType,
    amount: Double,
    currency: String,
    datetime: String,
    remainingAmount: Double,
    paymentComplete: Boolean = false,
    onClick: () -> Unit
) {
  Column(
      modifier = Modifier
          .padding(20.dp, 10.dp)
          .fillMaxWidth()
          .height(50.dp)
          .background(MaterialTheme.colorScheme.background.copy(alpha = 0.2f), normalCutShape)
          .border(
              1.dp,
              color = if (paymentComplete) Color(0xFF4CAF50)
              else
                  if (debitType == DebitType.In) MaterialTheme.colorScheme.primary else Color.Red,
              shape = normalCutShape
          )
          .clickable { onClick() }
          .padding(18.dp, 2.dp),
  ) {
      SpacedAroundRow {
          Text(text = name)
          Money(amount, currency)
      }

      SpacedAroundRow {
          MinText(text = datetime)
          Money(remainingAmount, currency, minText = true)
      }
  }
}
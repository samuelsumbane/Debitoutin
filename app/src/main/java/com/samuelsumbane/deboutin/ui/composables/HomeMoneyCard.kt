package com.samuelsumbane.deboutin.ui.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun HomeMoneyCard(
    amount: Double,
//    title: String,
    subTitle: String,
    modifier: Modifier = Modifier
) {
  Column(
      modifier = modifier

  )  {
/*      Text(
          text = title,
          fontSize = 25.sp
      )*/

      Text(
          text = amount.toString(),
          fontWeight = FontWeight.Bold,
          fontSize = 35.sp
      )

      Text(
          text = subTitle,
          fontSize = 15.sp
      )
  }
}
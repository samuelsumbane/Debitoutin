package com.samuelsumbane.deboutin.ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.samuelsumbane.deboutin.core.moneyFormat

/*
@Composable
fun HomeMoneyCard(
    amount: Double,
    subTitle: String,
    modifier: Modifier = Modifier
) {
  Column(
      modifier = modifier
          .padding(20.dp, 0.dp),
      horizontalAlignment = Alignment.CenterHorizontally
  )  {
      Text(
          text = amount.toString(),
          fontWeight = FontWeight.Bold,
          fontSize = 35.sp
      )

      Text(
          text = subTitle,
          fontSize = 15.sp,
          modifier = Modifier.background(Color.Blue)
      )
  }
}*/

@Composable
fun CircularContainer(
    amount: Double,
    subTitle: String,
    currency: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .size(225.dp)
                .border(2.dp, MaterialTheme.colorScheme.onBackground.copy(0.5f), RoundedCornerShape(50)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = amount.moneyFormat(),
                    fontWeight = FontWeight.Bold,
                    fontSize = if (amount.toString().length < 8) 30.sp else 25.sp,
                    modifier = Modifier
                        .padding(end = 5.dp)
                )

                Text(
                    text = currency,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }
        }

        Text(text = subTitle, fontSize = 14.sp)
    }
}
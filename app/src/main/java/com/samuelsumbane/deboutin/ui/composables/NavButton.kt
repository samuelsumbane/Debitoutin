package com.samuelsumbane.deboutin.ui.composables

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.samuelsumbane.deboutin.ui.minCutShape

@Composable
fun NavButton(
    text: String,
    icon: Painter,
    activePage: String,
    onClick: () -> Unit
) {
    val textColor = MaterialTheme.colorScheme.onBackground
    val activeColor = Color(0xFF2196F3)

    Column(
        modifier = Modifier
            .padding(5.dp)
            .background(Color.Transparent, minCutShape)
            .padding(8.dp, 0.dp)
            .clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = icon,
            contentDescription = null,
            tint = if (activePage == text) activeColor else textColor,
            modifier = Modifier.size(25.dp)
        )

        Text(
            text = text,
            color = if (activePage == text) activeColor else textColor,
            fontSize = 13.sp
        )
    }
}
package com.samuelsumbane.deboutin.ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp

@Composable
fun NavButton(
    text: String,
    icon: Painter,
    activePage: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        contentPadding = PaddingValues(0.dp),
        modifier = Modifier
            .background(Color.Blue)
    ) {
        Column(
            modifier = Modifier
        ) {
            Icon(painter = icon, contentDescription = null, tint = if (activePage == text) Color.Blue else Color.Black)
            Text(text = text, color = if (activePage == text) Color.Blue else Color.Black)
        }
    }
}
package com.samuelsumbane.deboutin.ui.composables

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.sp

@Composable
fun HomePageTitle(modifier: Modifier = Modifier) {
    Text(
        text = "Deboutin",
        fontStyle = FontStyle.Italic,
        fontSize = 28.sp,
        modifier = modifier
    )
}
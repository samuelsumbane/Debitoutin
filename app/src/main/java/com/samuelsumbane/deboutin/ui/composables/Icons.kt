package com.samuelsumbane.deboutin.ui.composables

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.samuelsumbane.deboutin.R

@Composable
fun ArrowIcon(
    modifier: Modifier = Modifier
) {
    Icon(
        painter = painterResource(R.drawable.keyboard_arrow_down),
        contentDescription = "Arrow up/down",
        modifier = modifier
    )
}

@Composable
fun OptionsIcon(
    modifier: Modifier = Modifier
) {
    Icon(
        painter = painterResource(R.drawable.more_vert),
        contentDescription = "Options",
        modifier = modifier.size(26.dp)
    )
}
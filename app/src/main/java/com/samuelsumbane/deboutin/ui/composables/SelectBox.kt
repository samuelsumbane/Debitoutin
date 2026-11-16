package com.samuelsumbane.deboutin.ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.samuelsumbane.deboutin.ui.normalExceptOneCutShape


@Composable
fun SelectBox(
    label: String? = null,
    selectedOption: String,
    optionList: List<String>,
    modifier: Modifier = Modifier,
    onOptionClicked: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    Column(
        modifier = modifier
            .padding(0.dp, 10.dp)
            .fillMaxWidth()
    ) {
        label?.let { Text(it) }

        Row(
            modifier = Modifier
                .height(40.dp)
                .background(MaterialTheme.colorScheme.secondary),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text  = selectedOption,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .padding(end = 10.dp)
                    .fillMaxWidth(0.90f)
                    .background(MaterialTheme.colorScheme.secondary)
                    .clickable { expanded = !expanded }
                    .padding(4.dp)
            )
            IconButton(
                onClick = { expanded = !expanded }
            ) {
                if (expanded) {
                    ArrowIcon(
                        modifier = Modifier
                            .rotate(180f)
                    )
                } else {
                    ArrowIcon()
                }
            }
        }

        if (expanded) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(10.dp, max = 240.dp)
                    .background(MaterialTheme.colorScheme.secondary.copy(0.8f), shape = normalExceptOneCutShape)
            ) {
                items(optionList) {
                    Text(
                        text = it,
                        modifier = Modifier
                            .padding(top = 10.dp, start = 5.dp, bottom = 10.dp)
                            .fillMaxWidth()
                            .clickable {
                                onOptionClicked(it)
                                expanded = false
                            }
                            .padding(10.dp)
                    )
                }
            }
        }
    }
}
package com.samuelsumbane.deboutin.ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.samuelsumbane.deboutin.R


@Composable
fun SearchInput(
    value: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    onValueChange: (String) -> Unit,
) {
    val colorScheme = MaterialTheme.colorScheme
    var expanded by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .padding(8.dp, 0.dp)
            .fillMaxWidth(0.90f),
        horizontalArrangement = Arrangement.End
    ) {
        if (expanded) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                textStyle = TextStyle(color = MaterialTheme.colorScheme.onBackground, fontSize = 17.sp),
                modifier = modifier
                    .fillMaxWidth(0.85f)
//            .background(color = Color.Transparent, RoundedCornerShape(2.dp))
                    .border(1.dp, colorScheme.onBackground, RoundedCornerShape(2.dp))
                    .height(40.dp),
                singleLine = true,
                decorationBox = @Composable { innerTextField ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(4.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.search),
                            contentDescription = "search Input",
                            tint = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(start = 7.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Box {
                            if (value.isEmpty()) {
                                Text(placeholder, color = MaterialTheme.colorScheme.onBackground, fontSize = 17.sp)
                            }
                            innerTextField()
                        }
                    }
                }
            )
        }

        IconButton(
            onClick = { expanded = !expanded },
            modifier = Modifier
                .padding(start = 10.dp)
        ) {
            if (!expanded) {
                Icon(
                    painter = painterResource(R.drawable.search),
                    contentDescription = "Search input",
                    modifier = Modifier
                        .size(28.dp)
                )
            } else {
                Icon(
                    painter = painterResource(R.drawable.searchoff),
                    contentDescription = "Close research",
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}
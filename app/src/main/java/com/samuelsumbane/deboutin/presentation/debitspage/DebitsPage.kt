package com.samuelsumbane.deboutin.presentation.debitspage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import com.samuelsumbane.deboutin.domain.model.DebitType
import com.samuelsumbane.deboutin.ui.composables.DebitItem
import com.samuelsumbane.deboutin.ui.composables.NavigationBar

class DebitPageScreen : Screen {
    @Composable
    override fun Content() {
        DebitsPage()
    }
}

@Composable
fun DebitsPage() {
    Scaffold(
      bottomBar = {
          NavigationBar("Debits")
      }
    ) { innerPadding ->
       Column(
           modifier = Modifier
               .padding(innerPadding)
       ) {
           Row(
               modifier = Modifier
                   .height(200.dp)
                   .background(Color.Blue)
           ) {

           }
           LazyColumn(

           ) {
              items(4) {
                  DebitItem("name", DebitType.In, 10.0)
              }
           }
       }
    }
}
package com.samuelsumbane.deboutin.presentation.debitspage

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.core.screen.Screen

class DebitPageScreen : Screen {
    @Composable
    override fun Content() {
        
    }
}

@Composable
fun DebitsPage() {
    Scaffold { innerPadding ->
       Column(
           modifier = Modifier
               .padding(innerPadding)
       ) {

       }
    }
}